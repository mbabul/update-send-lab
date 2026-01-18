package com.updatesend.demo.updatesend_lab.some

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface SomeRepository : JpaRepository<SomeEntity, Int>