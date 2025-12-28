import java.util.ArrayList;
import java.util.List;

/**
 * Класс Institute - кафедра университета
 */
public class Institute {
    private String name;
    private String address;
    private List<ResearchAssociate> researchAssociates; // Список научных сотрудников кафедры

    /**
     * Конструктор кафедры
     * @param name название кафедры
     * @param address адрес кафедры
     */
    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
        this.researchAssociates = new ArrayList<>();
    }

    // Геттеры и сеттеры
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<ResearchAssociate> getResearchAssociates() {
        return researchAssociates;
    }

    /**
     * Добавляет научного сотрудника на кафедру
     * @param researchAssociate научный сотрудник
     */
    public void addResearchAssociate(ResearchAssociate researchAssociate) {
        if (researchAssociate != null && !researchAssociates.contains(researchAssociate)) {
            researchAssociates.add(researchAssociate);
            researchAssociate.addInstitute(this); // Устанавливаем обратную связь
        }
    }

    @Override
    public String toString() {
        return "Institute{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}



