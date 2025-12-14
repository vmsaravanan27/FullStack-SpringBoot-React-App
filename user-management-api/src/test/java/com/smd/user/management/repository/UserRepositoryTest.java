//package com.smd.user.management.repository;
//
//import com.smd.user.management.entity.RoleTbl;
//import com.smd.user.management.entity.UserTbl;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
//import org.springframework.test.context.ActiveProfiles;
//
//import java.time.LocalDate;
//import java.util.Optional;
//
//import static org.assertj.core.api.Assertions.assertThat;
//
//@DataJpaTest
//@ActiveProfiles("test")
//class UserRepositoryTest {
//
//    private @Autowired UserRepository userRepository;
//
//    private @Autowired RoleRepository roleRepository;
//
//    private RoleTbl roleAdmin;
//    private RoleTbl roleEditor;
//
//    @BeforeEach
//    void setUp() {
//        // Create base roles (common for all tests; transaction rolls back after each)
//        roleAdmin = roleRepository.save(newRole("ADMIN"));
//        roleEditor = roleRepository.save(newRole("EDITOR"));
//    }
//
//    private RoleTbl newRole(String name) {
//        RoleTbl r = new RoleTbl();
//        r.setRoleName(name);
//        return r;
//    }
//
//    private UserTbl newUser(String email) {
//        UserTbl u = new UserTbl();
//        u.setFirstName("Saravanan");
//        u.setLastName("Manickam");
//        u.setEmailId(email);
//        u.setMobileNumber("9876543210");
//        u.setDateOfBirth(LocalDate.of(1990, 9, 27));
//        return u;
//    }
//
//    @Test
//    @DisplayName("CREATE: save user with multiple roles")
//    void createUserWithRoles() {
//        // Arrange
//        UserTbl user = newUser("sara@example.com");
//        user.addRole(roleAdmin);
//        user.addRole(roleEditor);
//
//        // Act
//        UserTbl saved = userRepository.save(user);
//
//        // Assert
//        assertThat(saved.getUserId()).isNotNull();
//        assertThat(saved.getRoles()).hasSize(2)
//                .extracting(RoleTbl::getRoleName)
//                .containsExactlyInAnyOrder("ADMIN", "EDITOR");
//
//        // Read back to verify join table persisted
//        Optional<UserTbl> byEmail = userRepository.findByEmailId("sara@example.com");
//        assertThat(byEmail).isPresent();
//        assertThat(byEmail.get().getRoles()).hasSize(2);
//    }
//
//    @Test
//    @DisplayName("READ: find user and roles by id/email")
//    void readUserAndRoles() {
//        // Seed
//        UserTbl user = newUser("reader@example.com");
//        user.addRole(roleAdmin);
//        UserTbl saved = userRepository.save(user);
//
//        // Act
//        Optional<UserTbl> loaded = userRepository.findById(saved.getUserId());
//
//        // Assert
//        assertThat(loaded).isPresent();
//        assertThat(loaded.get().getEmailId()).isEqualTo("reader@example.com");
//        assertThat(loaded.get().getRoles()).hasSize(1)
//                .first()
//                .extracting(RoleTbl::getRoleName)
//                .isEqualTo("ADMIN");
//    }
//
//    @Test
//    @DisplayName("UPDATE: add/remove roles and update user fields")
//    void updateUserRolesAndFields() {
//        // Seed
//        UserTbl user = newUser("update@example.com");
//        user.addRole(roleAdmin);
//        UserTbl saved = userRepository.save(user);
//
//        // Act: add another role
//        saved.addRole(roleEditor);
//        saved.setMobileNumber("9000012345");
//        UserTbl updated = userRepository.save(saved);
//
//        // Assert
//        assertThat(updated.getRoles()).hasSize(2);
//        assertThat(updated.getMobileNumber()).isEqualTo("9000012345");
//
//        // Act: remove a role
//        updated.removeRole(roleAdmin);
//        UserTbl afterRemoval = userRepository.save(updated);
//
//        // Assert removal
//        assertThat(afterRemoval.getRoles())
//                .hasSize(1)
//                .first()
//                .extracting(RoleTbl::getRoleName)
//                .isEqualTo("EDITOR");
//    }
//
//    @Test
//    @DisplayName("DELETE: delete user should remove join rows (roles remain)")
//    void deleteUserKeepsRoles() {
//        // Seed
//        UserTbl user = newUser("delete@example.com");
//        user.addRole(roleAdmin);
//        user.addRole(roleEditor);
//        UserTbl saved = userRepository.save(user);
//
//        Integer userId = saved.getUserId();
//
//        // Act
//        userRepository.deleteById(userId);
//
//        // Assert: user gone
//        assertThat(userRepository.findById(userId)).isEmpty();
//
//        // Roles should still exist (no cascade remove on ManyToMany)
//        assertThat(roleRepository.findByRoleName("ADMIN")).isPresent();
//        assertThat(roleRepository.findByRoleName("EDITOR")).isPresent();
//    }
//}
