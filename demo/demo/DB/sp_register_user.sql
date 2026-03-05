CREATE PROCEDURE sp_register_user(
    IN p_user_id VARCHAR(20),
    IN p_user_name VARCHAR(50),
    IN p_email VARCHAR(100),
    IN p_password VARCHAR(100),
    IN p_account VARCHAR(50)
)
BEGIN
INSERT INTO users(user_id, user_name, email, password, account)
VALUES(p_user_id, p_user_name, p_email, p_password, p_account);
END
