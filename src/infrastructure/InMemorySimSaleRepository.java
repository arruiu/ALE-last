package infrastructure;

import domain.SimSale;
import domain.SimSaleRepository;

import java.util.ArrayList;
import java.util.List;
import domain.Tariffs;
import java.util.Map;

public class InMemorySimSaleRepository implements SimSaleRepository {

    private static final String[] START_DATA = {
            "03.12.2026; Анна Смирнова; 4512; 123456; 450-001; +79121234567; Безлим",
            "03.12.2026; Иван Петров; 4512; 234567; 450-002; +79121234568; Старт",
            "03.12.2026; Ольга Иванова; 4513; 345678; 450-003; +79031112233; Оптимум",
            "01.12.2026; Пётр Соколов; 4513; 456789; 450-004; +79031112234; Премиум",
            "28.11.2026; Мария Лебедева; 4514; 567890; 450-005; +79129998877; Безлим",
            "27.11.2026; Дмитрий Ким; 4514; 678901; 450-006; +79035556677; Старт",
            "20.11.2026; Сергей Волков; 4515; 789012; 450-007; +79261112233; Оптимум",
            "15.10.2026; Елена Морозова; 4515; 890123; 450-008; +79261112234; Безлим",
            "05.03.2026; Анна Смирнова; 4512; 123456; 450-001; +79121234569; Премиум",
            "12.12.2025; Иван Петров; 4512; 234567; 450-002; +79121234570; Старт",
            "02.12.2026; Артём Новиков; 4516; 901234; 450-009; +79811112233; Оптимум",
            "03.12.2026; Артём Новиков; 4516; 901234; 450-009; +79811112234; Безлим"
    };

    private final List<SimSale> journal = new ArrayList<>();

    public InMemorySimSaleRepository() {
        SimSaleParser parser = new SimSaleParser(Tariffs.PRICES);
        for (String line : START_DATA) {
            SimSale sale = parser.parse(line);
            if (sale != null) journal.add(sale);
        }
    }

    @Override public List<SimSale> findAll() { return new ArrayList<>(journal); }
    @Override public void add(SimSale sale) { journal.add(sale); }
    @Override public boolean existsByPhone(String phone) { return journal.stream().anyMatch(s -> s.phone().equals(phone)); }
}


