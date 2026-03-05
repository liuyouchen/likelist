<template>
  <div id="app" style="display:flex; flex-direction:column; height:100vh; padding:10px;">

    <!-- 登入頁 -->
    <div v-if="currentView === 'login'">
      <h2>登入</h2>
      <form @submit.prevent="loginUser">
        <div>
          <label>UserID:</label>
          <input v-model="loginForm.userID" required />
        </div>
        <div>
          <label>Password:</label>
          <input type="password" v-model="loginForm.password" required />
        </div>
        <button type="submit">登入</button>
      </form>

    </div>

    <!-- 註冊頁 -->
    <div v-if="currentView === 'register'">
      <h2>註冊</h2>
      <form @submit.prevent="registerUser">
        <div>
          <label>UserID:</label>
          <input v-model="registerForm.userID" required />
        </div>
        <div>
          <label>UserName:</label>
          <input v-model="registerForm.userName" required />
        </div>
        <div>
          <label>Email:</label>
          <input type="email" v-model="registerForm.email" required />
        </div>
        <div>
          <label>Password:</label>
          <input type="password" v-model="registerForm.password" required />
        </div>
        <button type="submit">註冊</button>
      </form>
      <p>已有帳號? <a href="#" @click.prevent="currentView='login'">登入</a></p>
      <p v-if="msg">{{ msg }}</p>
    </div>

    <!-- 主頁 -->
    <div v-if="currentView === 'home'" style="display:flex; flex-direction:column; height:100%;">
      <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:10px;">
        <div>
          <span>歡迎, {{ userName }} (UserID: {{ userID }})</span>
        </div>
        <div>
          <label>帳號:</label>
          <select v-model="currentAccount" @change="loadLikeList">
            <option v-for="acc in accounts" :key="acc" :value="acc">
              {{ acc }}
            </option>
          </select>
          <button @click="logout">登出</button>
        </div>
      </div>

      <div style="display:flex; flex:1; gap:20px;">
        <!-- 左側 Product 清單 -->
        <div style="flex:1; border:1px solid #ccc; padding:10px; overflow:auto;">
          <h3>產品清單</h3>
          <table border="1" width="100%">
            <tr>
              <th>產品名稱</th>
              <th>價格</th>
              <th>手續費率</th>
              <th>數量</th>
              <th>操作</th>
            </tr>
            <tr v-for="p in products" :key="p.no">
              <td>{{ p.productName }}</td>
              <td>{{ p.price }}</td>
              <td>{{ (p.feeRate*100).toFixed(2) }}%</td>
              <td>
                <input type="number" v-model.number="p.quantity" min="1" style="width:60px"/>
              </td>
              <td>
                <button @click="addLike(p)">加入喜好</button>
              </td>
            </tr>
          </table>
        </div>

        <!-- 右側 LikeList -->
        <div style="flex:1; border:1px solid #ccc; padding:10px; overflow:auto;">
          <h3>已加入商品 (帳號: {{ currentAccount }})</h3>
          <table border="1" width="100%">
            <tr>
              <th>產品名稱</th>
              <th>價格</th>
              <th>數量</th>
              <th>手續費</th>
              <th>總金額</th>
              <th>操作</th>
            </tr>
            <tr v-for="like in likeList" :key="like.sn">
              <td>{{ like.product.productName }}</td>
              <td>{{ like.product.price }}</td>
              <td>{{ like.purchaseQuantity }}</td>
              <td>{{ like.totalFee.toFixed(2) }}</td>
              <td>{{ like.totalAmount.toFixed(2) }}</td>
              <td><button @click="removeLike(like.sn)">刪除</button></td>
            </tr>
          </table>
        </div>
      </div>
    </div>

  </div>
</template>

<script>
import axios from 'axios';

export default {
  data() {
    return {
      currentView: 'login',
      loginForm: { userID: '', password: '' },
      registerForm: { userID: '', userName: '', email: '', password: '' },
      errorMsg: '',
      msg: '',
      userID: '',
      userName: '',
      accounts: [],
      currentAccount: '',
      products: [],
      likeList: []
    };
  },
  methods: {
    async loginUser() {
      try {
        const res = await axios.post('http://localhost:8080/api/user/login', this.loginForm);
        if (res.data.userID) {
          this.userID = res.data.userID;
          this.userName = res.data.userName;
          this.accounts = res.data.accounts;
          this.currentAccount = this.accounts[0] || '';
          localStorage.setItem('userID', this.userID);
          this.currentView = 'home';
          await this.loadProducts();
          await this.loadLikeList();
        } else {
          this.errorMsg = '登入失敗，帳號或密碼錯誤';
        }
      } catch (err) {
        console.error(err);
        this.errorMsg = '登入失敗，請確認後端啟動';
      }
    },
    async registerUser() {
      try {
        const res = await axios.post('http://localhost:8080/api/user/register', this.registerForm);
        this.msg = res.data;
        if (res.data === '註冊成功') {
          this.currentView = 'login';
        }
      } catch (err) {
        console.error(err);
        this.msg = '註冊失敗';
      }
    },
    logout() {
      localStorage.removeItem('userID');
      this.userID = '';
      this.userName = '';
      this.currentView = 'login';
    },
    async loadProducts() {
      const res = await axios.get('http://localhost:8080/api/products');
      this.products = res.data.map(p => ({ ...p, quantity: 1 }));
    },
    async loadLikeList() {
      if (!this.currentAccount) return;
      const res = await axios.get(`http://localhost:8080/api/likes/account/${this.currentAccount}`);
      this.likeList = res.data;
    },
    async addLike(product) {
      if (!this.currentAccount) return alert('請先選擇帳號');
      const req = { account: this.currentAccount, productNo: product.no, quantity: product.quantity };
      await axios.post('http://localhost:8080/api/likes', req);
      await this.loadLikeList();
    },
    async removeLike(sn) {
      await axios.delete(`http://localhost:8080/api/likes/${sn}`);
      await this.loadLikeList();
    }
  },
  mounted() {
    const savedID = localStorage.getItem('userID');
    if (savedID) {
      this.userID = savedID;
      this.currentView = 'home';
      this.loadProducts();
      this.loadLikeList();
    }
  }
};
</script>

<style>
table { border-collapse: collapse; }
th, td { padding: 5px; text-align: center; }
</style>