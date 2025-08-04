package com.bs.boot.boottest.member.model.dao;

import com.bs.boot.boottest.member.model.entity.MemberEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CriteriaDao {
    @PersistenceContext
    private EntityManager em;

    public List<MemberEntity> findAllCriteria(String name){
        CriteriaBuilder cb=em.getCriteriaBuilder();
        CriteriaQuery<MemberEntity> cquery=cb.createQuery(MemberEntity.class);
        Root<MemberEntity> member=cquery.from(MemberEntity.class);
        cquery.select(member);
        List<Predicate> predicates=new ArrayList<>();
        if(name!=null&&!name.equals(""))
            predicates.add(cb.like(member.get("name"),"%"+name+"%"));
        if(predicates.size()>0)
            cquery.where(predicates.toArray(new Predicate[predicates.size()]));
        TypedQuery<MemberEntity> query=em.createQuery(cquery);
        return query.getResultList();
    }

}
