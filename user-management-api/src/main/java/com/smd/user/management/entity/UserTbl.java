package com.smd.user.management.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "USER_TBL")
public class UserTbl extends AbstractEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "USER_ID")
    private Integer userId;

    @Column(name = "FIRST_NAME")
    private String firstName;

    @Column(name = "LAST_NAME")
    private String lastName;

    @Column(name = "DOB")
    private LocalDate dateOfBirth;

    @Column(name = "MOBILE_NUMBER", unique = true)
    private String mobileNumber;

    @Column(name = "EMAIL_ID", unique = true)
    private String emailId;

    @Column(name = "passcode", nullable = false)
    private String passcode;

    // Unidirectional: only UserTbl has roles
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "USER_ROLE_MAP",
            joinColumns = @JoinColumn(name = "USER_ID"),
            inverseJoinColumns = @JoinColumn(name = "ROLE_ID"))
    private Set<RoleTbl> roles = new HashSet<>();

    // --- convenience methods ---
    public void addRole(RoleTbl role) {
        this.roles.add(role);
    }

    public void removeRole(RoleTbl role) {
        this.roles.remove(role);
    }

    // --- equals & hashCode ---
    // Use business key (emailId) if unique; otherwise use ID with caution
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserTbl that)) return false;
        return Objects.equals(emailId, that.emailId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(emailId);
    }

    // --- getters/setters ---
    public Integer getUserId() {
        return userId;
    }
    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }
    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getEmailId() {
        return emailId;
    }
    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getPasscode() {
        return passcode;
    }
    public void setPasscode(String passcode) {
        this.passcode = passcode;
    }

    public Set<RoleTbl> getRoles() {
        return roles;
    }
    public void setRoles(Set<RoleTbl> roles) {
        this.roles = roles;
    }

}
