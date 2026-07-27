package ca.sheridancollege.dobariyz.beans;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(
    name = "market_data",
    indexes = {
        @Index(name = "idx_market_data_index_timestamp", columnList = "index_id,timestamp DESC")
    }
)
public class MarketData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "index_id")
    private Long indexId;

    private Double openPrice;
    private Double currentPrice;
    private Double percentChange;

    private Boolean isMarketOpen;

    private LocalDateTime timestamp;
}
