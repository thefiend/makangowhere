package com.example.makangowhere.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RoleTest {

    @Test
    public void shouldCreateNewRole() {
        RoleName name = RoleName.ROLE_USER;

        Role role = new Role(name);

        assertThat(role).isNotNull();
        assertThat(role.getName()).isEqualTo(name);
    }

    @Test
    public void shouldGetAndSetId() {
        Role role = new Role(RoleName.ROLE_USER);

        role.setId(1L);

        assertThat(role.getId()).isEqualTo(1L);
    }

    @Test
    public void shouldGetAndSetName() {
        Role role = new Role(RoleName.ROLE_USER);

        role.setName(RoleName.ROLE_ADMIN);

        assertThat(role.getName()).isEqualTo(RoleName.ROLE_ADMIN);
    }

    @Test
    public void shouldNotEqualAnotherRoleWithADifferentId() {
        Role role1 = new Role(RoleName.ROLE_USER);
        role1.setId(1L);
        Role role2 = new Role(RoleName.ROLE_USER);
        role2.setId(2L);

        assertThat(role1).isNotEqualTo(role2);
    }

    @Test
    public void shouldNotEqualAnotherRoleWithADifferentName() {
        Role role1 = new Role(RoleName.ROLE_USER);
        role1.setId(1L);
        Role role2 = new Role(RoleName.ROLE_ADMIN);
        role2.setId(1L);

        assertThat(role1).isNotEqualTo(role2);
    }

    @Test
    public void shouldHaveADifferentHashCodeAsAnotherRoleWithADifferentId() {
        Role role1 = new Role(RoleName.ROLE_USER);
        role1.setId(1L);
        Role role2 = new Role(RoleName.ROLE_USER);
        role2.setId(2L);

        assertThat(role1.hashCode()).isNotEqualTo(role2.hashCode());
    }

    @Test
    public void shouldHaveADifferentHashCodeAsAnotherRoleWithADifferentName() {
        Role role1 = new Role(RoleName.ROLE_USER);
        role1.setId(1L);
        Role role2 = new Role(RoleName.ROLE_ADMIN);
        role2.setId(1L);

        assertThat(role1.hashCode()).isNotEqualTo(role2.hashCode());
    }
}