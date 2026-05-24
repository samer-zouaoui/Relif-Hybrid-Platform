    package service;

    import model.User;
    import model.UserProfil;
    import utils.MyDatabse;

    import java.sql.*;
    import java.util.ArrayList;
    import java.util.List;

    public class UserServiceUser implements IService_User<User> {

        private Connection con;
        private UserProfilServiceUser userProfilService;

        public UserServiceUser() {
            con = MyDatabse.getInstance().getCon();
            userProfilService = new UserProfilServiceUser();
        }

        @Override
        public void add(User user) {
            String sql = "INSERT INTO `user` (`nom_user`, `prenom_user`, `email_user`, `num_user`, `adresse_user`, `age_user`, `pw_user`, `date_inscri`) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            try (PreparedStatement preparedStatement = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                preparedStatement.setString(1, user.getNom_user());
                preparedStatement.setString(2, user.getPrenom_user());
                preparedStatement.setString(3, user.getEmail_user());
                preparedStatement.setString(4, user.getNum_user());
                preparedStatement.setString(5, user.getAdresse_user());
                preparedStatement.setInt(6, user.getAge_user());
                preparedStatement.setString(7, user.getPw_user());
                preparedStatement.setDate(8, new java.sql.Date(user.getDate_inscri().getTime()));

                int affectedRows = preparedStatement.executeUpdate();

                if (affectedRows > 0) {
                    ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
                    if (generatedKeys.next()) {
                        int userId = generatedKeys.getInt(1);

                        UserProfil userProfil = new UserProfil();
                        userProfil.setDescription("Profil par défaut");
                        userProfil.setPreferance("Aucune préférence");
                        userProfil.setId_user(userId);

                        userProfilService.add(userProfil);
                    }
                }
            } catch (SQLException e) {
                System.err.println("Erreur lors de l'ajout de l'utilisateur : " + e.getMessage());
            }
        }

        @Override
        public void update(User user) {
            String sql = "UPDATE `user` SET nom_user = ?, prenom_user = ?, email_user = ?, num_user = ?, adresse_user = ?, age_user = ?, point_user = ?, pw_user = ? WHERE id_user = ?";

            try (PreparedStatement preparedStatement = con.prepareStatement(sql)) {
                preparedStatement.setString(1, user.getNom_user());
                preparedStatement.setString(2, user.getPrenom_user());
                preparedStatement.setString(3, user.getEmail_user());
                preparedStatement.setString(4, user.getNum_user());
                preparedStatement.setString(5, user.getAdresse_user());
                preparedStatement.setInt(6, user.getAge_user());
                preparedStatement.setInt(7, user.getPoint_user());
                preparedStatement.setString(8, user.getPw_user());
                preparedStatement.setInt(9, user.getId_user());

                preparedStatement.executeUpdate();
            } catch (SQLException e) {
                System.out.println("Erreur lors de la mise à jour de l'utilisateur : " + e.getMessage());
            }
        }

        @Override
        public void delete(int id) {
            String sql = "DELETE FROM `user` WHERE id_user = ?";

            try (PreparedStatement preparedStatement = con.prepareStatement(sql)) {
                preparedStatement.setInt(1, id);
                preparedStatement.executeUpdate();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }

        @Override
        public List<User> display() {
            String query = "SELECT * FROM `user`";
            List<User> users = new ArrayList<>();

            if (con == null) {
                System.out.println("Erreur: Connexion à la base de données non établie");
                return users;
            }

            try (Statement statement = con.createStatement();
                 ResultSet rs = statement.executeQuery(query)) {

                while (rs.next()) {
                    User user = new User();
                    user.setId_user(rs.getInt("id_user"));
                    user.setNom_user(rs.getString("nom_user"));
                    user.setPrenom_user(rs.getString("prenom_user"));
                    user.setEmail_user(rs.getString("email_user"));
                    user.setNum_user(rs.getString("num_user"));
                    user.setAdresse_user(rs.getString("adresse_user"));
                    user.setAge_user(rs.getInt("age_user"));
                    user.setPoint_user(rs.getInt("point_user"));
                    user.setPw_user(rs.getString("pw_user"));
                    user.setDate_inscri(rs.getDate("date_inscri"));
                    users.add(user);
                }
            } catch (SQLException e) {
                System.out.println("Erreur SQL: " + e.getMessage());
            }

            return users;
        }

        public User login(String email, String password) {
            String sql = "SELECT * FROM `user` WHERE email_user = ? AND pw_user = ?";

            try (PreparedStatement preparedStatement = con.prepareStatement(sql)) {
                preparedStatement.setString(1, email);
                preparedStatement.setString(2, password);

                ResultSet rs = preparedStatement.executeQuery();

                if (rs.next()) {
                    User user = new User();
                    user.setId_user(rs.getInt("id_user"));
                    user.setNom_user(rs.getString("nom_user"));
                    user.setPrenom_user(rs.getString("prenom_user"));
                    user.setEmail_user(rs.getString("email_user"));
                    user.setNum_user(rs.getString("num_user"));
                    user.setAdresse_user(rs.getString("adresse_user"));
                    user.setAge_user(rs.getInt("age_user"));
                    user.setPoint_user(rs.getInt("point_user"));
                    user.setPw_user(rs.getString("pw_user"));
                    user.setDate_inscri(rs.getDate("date_inscri"));

                    return user;
                }
            } catch (SQLException e) {
                System.err.println("Erreur lors de la connexion : " + e.getMessage());
            }

            return null;
        }


        public List<Integer> getAllUserIds() {
            List<Integer> userIds = new ArrayList<>();
            String sql = "SELECT id_user FROM `user`"; // Assurez-vous que c'est bien le nom correct de la colonne

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    userIds.add(rs.getInt("id_user"));
                }
            } catch (SQLException e) {
                System.err.println("Erreur lors de la récupération des IDs utilisateurs : " + e.getMessage());
            }

            return userIds;
        }


        public User getUserByEmail(String email) {
            String sql = "SELECT * FROM `user` WHERE email_user = ?";

            try (PreparedStatement preparedStatement = con.prepareStatement(sql)) {
                preparedStatement.setString(1, email);

                ResultSet rs = preparedStatement.executeQuery();

                if (rs.next()) {
                    User user = new User();
                    user.setId_user(rs.getInt("id_user"));
                    user.setNom_user(rs.getString("nom_user"));
                    user.setPrenom_user(rs.getString("prenom_user"));
                    user.setEmail_user(rs.getString("email_user"));
                    user.setNum_user(rs.getString("num_user"));
                    user.setAdresse_user(rs.getString("adresse_user"));
                    user.setAge_user(rs.getInt("age_user"));
                    user.setPoint_user(rs.getInt("point_user"));
                    user.setPw_user(rs.getString("pw_user"));
                    user.setDate_inscri(rs.getDate("date_inscri"));

                    return user;
                }
            } catch (SQLException e) {
                System.err.println("Erreur lors de la récupération de l'utilisateur par e-mail : " + e.getMessage());
            }

            return null; // Retourne null si l'utilisateur n'est pas trouvé
        }

        public void updatePassword(int userId, String newPassword) {
            String sql = "UPDATE `user` SET pw_user = ? WHERE id_user = ?";

            try (PreparedStatement preparedStatement = con.prepareStatement(sql)) {
                preparedStatement.setString(1, newPassword);
                preparedStatement.setInt(2, userId);

                preparedStatement.executeUpdate();
            } catch (SQLException e) {
                System.err.println("Erreur lors de la mise à jour du mot de passe : " + e.getMessage());
            }
        }

        public void storeVerificationCode(int userId, int code) {
            String sql = "UPDATE `user` SET reset_code = ? WHERE id_user = ?";

            try (PreparedStatement preparedStatement = con.prepareStatement(sql)) {
                preparedStatement.setInt(1, code);
                preparedStatement.setInt(2, userId);
                preparedStatement.executeUpdate();
            } catch (SQLException e) {
                System.err.println("Erreur lors de l'enregistrement du code de vérification : " + e.getMessage());
            }
        }

        public boolean verifyCode(int userId, int code) {
            String sql = "SELECT * FROM `user` WHERE id_user = ? AND reset_code = ?";

            try (PreparedStatement preparedStatement = con.prepareStatement(sql)) {
                preparedStatement.setInt(1, userId);
                preparedStatement.setInt(2, code);

                ResultSet rs = preparedStatement.executeQuery();
                return rs.next();
            } catch (SQLException e) {
                System.err.println("Erreur lors de la vérification du code : " + e.getMessage());
            }

            return false;
        }


    }
