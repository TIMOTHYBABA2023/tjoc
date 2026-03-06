package com.ledgerapp.backend.models.approles;

import com.ledgerapp.backend.common.BaseEntity;
import jakarta.persistence.Table;
import lombok.experimental.SuperBuilder;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "roles")
@SuperBuilder
public class Role extends BaseEntity {

    @Column(length = 20, nullable = false, unique = true)
    private String roleName; // e.g., "ROLE_USER", "ROLE_ADMIN"

//    @ManyToMany(fetch = FetchType.EAGER)
//    @JoinTable(
//            name = "role_permissions",
//            joinColumns = @JoinColumn(name = "role_id"),
//            inverseJoinColumns = @JoinColumn(name = "permission_id")
//    )
//    private Set<PermissionItem> permissionItemSet = new HashSet<>();
}