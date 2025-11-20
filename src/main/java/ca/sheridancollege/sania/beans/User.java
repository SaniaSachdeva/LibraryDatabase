package ca.sheridancollege.sania.beans;

    import lombok.Data;

    @Data
    public class User {
        private Long userid;
        private String email;
        private String encryptedpassword;
        private boolean enabled; 
        
        private String password;

    }

