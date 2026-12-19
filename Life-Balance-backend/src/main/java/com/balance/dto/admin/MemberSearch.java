package com.balance.dto.admin;

import com.balance.model.entity.Account;
import com.balance.model.entity.enums.Role;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class MemberSearch {

    private String keyword;
    private Role role;
    private Boolean active;


    public String getKeyword() {
        return keyword;
    }


    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }


    public Role getRole() {
        return role;
    }


    public void setRole(Role role) {
        this.role = role;
    }


    public Boolean getActive() {
        return active;
    }


    public void setActive(Boolean active) {
        this.active = active;
    }


    public List<Predicate> where(
            CriteriaBuilder cb,
            Root<Account> root) {


        List<Predicate> predicates =
                new ArrayList<>();


        if(keyword != null && !keyword.isBlank()) {

            predicates.add(
                    cb.or(
                            cb.like(
                                    cb.lower(root.get("name")),
                                    "%" + keyword.toLowerCase() + "%"
                            ),
                            cb.like(
                                    cb.lower(root.get("email")),
                                    "%" + keyword.toLowerCase() + "%"
                            )
                    )
            );
        }


        if(role != null) {

            predicates.add(
                    cb.equal(
                            root.get("role"),
                            role
                    )
            );
        }


        if(active != null) {

            predicates.add(
                    cb.equal(
                            root.get("active"),
                            active
                    )
            );
        }


        return predicates;
    }
}


