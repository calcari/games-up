package com.gamesUP.gamesUP.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.gamesUP.gamesUP.entities.Game;

import java.util.List;
import java.util.Optional;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {

    @Query("""
                SELECT game FROM Game game
                JOIN FETCH game.author
                JOIN FETCH game.publisher
                LEFT JOIN FETCH game.genre
                LEFT JOIN FETCH game.category
            """)
    List<Game> findAllPopulated();

    @Query("""
                SELECT game FROM Game game
                JOIN FETCH game.author
                JOIN FETCH game.publisher
                LEFT JOIN FETCH game.genre
                LEFT JOIN FETCH game.category
                WHERE game.id = :id
            """)
    Optional<Game> findByIdPopulated(Long id);

    @Query("""
                SELECT game FROM Game game
                WHERE (:name IS NULL OR LOWER(game.name) LIKE CONCAT('%', LOWER(:name), '%'))
                AND (:genreIds IS NULL OR game.genre.id IN :genreIds)
                AND (:categoryIds IS NULL OR game.category.id IN :categoryIds)
            """)
    List<Game> search(
            @Param("name") String name,
            @Param("genreIds") List<Long> genreIds,
            @Param("categoryIds") List<Long> categoryIds);

    @Query("""
                SELECT game FROM Game game
                JOIN FETCH game.author
                JOIN FETCH game.publisher
                LEFT JOIN FETCH game.genre
                LEFT JOIN FETCH game.category
                WHERE (:name IS NULL OR LOWER(game.name) LIKE CONCAT('%', LOWER(:name), '%'))
                AND (:genreIds IS NULL OR genre.id IN :genreIds)
                AND (:categoryIds IS NULL OR category.id IN :categoryIds)
            """)
    List<Game> searchPopulated(
            @Param("name") String name,
            @Param("genreIds") List<Long> genreIds,
            @Param("categoryIds") List<Long> categoryIds);

    @Query("""
                SELECT game FROM Game game
                JOIN FETCH game.author
                JOIN FETCH game.publisher
                LEFT JOIN FETCH game.genre
                LEFT JOIN FETCH game.category
                JOIN game.wishedBy user
                WHERE user.id = :userId
            """)
    List<Game> wishlistPopulated(Long userId);
}
