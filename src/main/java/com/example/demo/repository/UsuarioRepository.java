package com.example.demo.repository;

import com.example.demo.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    @Query("SELECT u FROM Usuario u WHERE u.logiUsua = :user AND u.passUsua = :pass")
    Optional<Usuario> findByLogiUsuaAndPassUsua(@Param("user") String user,
                                                @Param("pass") String pass);

    Optional<Usuario> findByLogiUsua(String logiUsua);
}