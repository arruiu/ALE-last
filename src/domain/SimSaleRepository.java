package domain;
import java.util.List;

public interface SimSaleRepository {
    /** Возвращает все записи журнала. */
    List<SimSale> findAll();

    /** Добавляет новую запись. */
    void add(SimSale sale);

    /** Проверяет, существует ли запись с таким телефоном. */
    boolean existsByPhone(String phone);
}

