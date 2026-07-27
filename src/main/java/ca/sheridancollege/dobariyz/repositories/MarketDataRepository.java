package ca.sheridancollege.dobariyz.repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import ca.sheridancollege.dobariyz.beans.MarketData;

@Repository
public interface MarketDataRepository extends JpaRepository<MarketData, Long> {
    
    @Query(
        value = """
            SELECT DISTINCT ON (index_id) *
            FROM market_data
            ORDER BY index_id, timestamp DESC, id DESC
        """,
        nativeQuery = true
    )
    List<MarketData> findLatestDataPerIndex();

    @Modifying
    @Transactional
    @Query(
        value = """
            DELETE FROM market_data md
            WHERE md.timestamp < :cutoff
            AND md.id NOT IN (
                SELECT latest.id
                FROM (
                    SELECT DISTINCT ON (index_id) id
                    FROM market_data
                    ORDER BY index_id, timestamp DESC, id DESC
                ) latest
            )
        """,
        nativeQuery = true
    )
    int deleteOldHistoryPreservingLatest(@Param("cutoff") LocalDateTime cutoff);
}
