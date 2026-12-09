package infrastructure;

import domain.SimSale;
import domain.SimSaleRepository;

import java.util.ArrayList;
import java.util.List;

public class InMemorySimSaleRepository implements SimSaleRepository {

    private final List<SimSale> journal = new ArrayList<>();

    public InMemorySimSaleRepository() {
        SimSaleParser parser = new SimSaleParser(DefaultSimShopModel.PRICES);
        for (String line : DefaultSimShopModel.START_DATA) {
            SimSale sale = parser.parse(line);
            if (sale != null) {
                journal.add(sale);
            }
        }
    }

    @Override
    public List<SimSale> findAll() {
        return new ArrayList<>(journal);
    }

    @Override
    public void add(SimSale sale) {
        journal.add(sale);
    }

    @Override
    public boolean existsByPhone(String phone) {
        return journal.stream().anyMatch(s -> s.phone().equals(phone));
    }
}

