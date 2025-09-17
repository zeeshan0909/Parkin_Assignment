package com.parkin.Library.Management.Mini_System.repository;

import com.parkin.Library.Management.Mini_System.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepo extends JpaRepository<Member, Long> {
}
