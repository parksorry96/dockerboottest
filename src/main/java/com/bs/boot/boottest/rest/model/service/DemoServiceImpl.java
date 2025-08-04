package com.bs.boot.boottest.rest.model.service;

import com.bs.boot.boottest.rest.model.dao.DemoRepository;
import com.bs.boot.boottest.rest.model.dto.DemoDTO;
import com.bs.boot.boottest.rest.model.entity.DemoEntity;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@RequiredArgsConstructor
@Service
public class DemoServiceImpl implements DemoService{

    private final DemoRepository demoRepository;

//    @PersistenceContext
//    private EntityManager em;
    @Transactional(readOnly = true)
    @Override
    public DemoDTO findByNo(Integer no) {
        return demoRepository.findById(no)
                .orElseThrow()
                .convert();
    }
    @Transactional(readOnly = true)
    @Override
    @Cacheable(value="demos",key="'demos'")
    public List<DemoDTO> findByAll() {

        new Thread(()->{
            try{
                System.out.println("demos서비스 실행!");
                Thread.sleep(5000);
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }).start();

        return demoRepository.findAll().stream()
                .map(DemoEntity::convert).toList();
    }

    @Transactional
    @Override
    @CacheEvict(value="demos",allEntries = true)//캐쉬를 삭제하는 어노테이션
    public boolean insertDemo(DemoDTO demo) {
        try{
            demoRepository.save(demo.convert());
        }catch(Exception e){
            throw new RuntimeException("저장실패");
        }
        return true;
    }

    @Transactional
    @Override
    @CacheEvict(value="demos",allEntries = true)
    public boolean updateDemo(DemoDTO demo) {
        DemoEntity d=demoRepository
                .findById(demo.getDevNo())
                .orElseThrow();

        d.setDevAge(demo.getDevAge());
        d.setDevName(demo.getDevName());

        return true;
    }

    @Transactional
    @Override
    @CacheEvict(value="demos",allEntries = true)
    public boolean deleteDemo(Integer no) {
        try {
            demoRepository.deleteById(no);
        }catch(Exception e){
            throw new RuntimeException("삭제실패");
        }
        return true;
    }
}
