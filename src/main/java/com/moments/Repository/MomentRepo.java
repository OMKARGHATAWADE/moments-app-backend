package com.moments.Repository;

import com.moments.Model.MomentModel;
import com.moments.Model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MomentRepo  extends JpaRepository<MomentModel, Long> {

    List<MomentModel> findByUser(UserModel user);
}
