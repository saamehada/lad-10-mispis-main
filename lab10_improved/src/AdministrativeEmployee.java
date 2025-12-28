/**
 * Класс AdministrativeEmployee - административный сотрудник
 * Наследуется от Employee
 */
public class AdministrativeEmployee extends Employee {
    
    /**
     * Конструктор административного сотрудника
     * @param socialSecurityNumber номер социального страхования
     * @param name имя сотрудника
     * @param email электронная почта
     */
    public AdministrativeEmployee(int socialSecurityNumber, String name, String email) {
        super(socialSecurityNumber, name, email);
    }

    @Override
    public void printEmployeeInfo() {
        System.out.println("=== Административный сотрудник ===");
        super.printEmployeeInfo();
    }
}



