CREATE PROCEDURE sp_login_user(
    IN p_userID VARCHAR(20),
    IN p_password VARCHAR(50)
)
BEGIN
SELECT *
FROM user
WHERE userID = p_userID
  AND password = p_password;
END