/**
 * Класс Lecturer - преподаватель
 * Наследуется от ResearchAssociate
 */
public class Lecturer extends ResearchAssociate {
    
    /**
     * Конструктор преподавателя
     * @param socialSecurityNumber номер социального страхования
     * @param name имя преподавателя
     * @param email электронная почта
     * @param fieldOfStudy область исследований
     */
    public Lecturer(int socialSecurityNumber, String name, String email, String fieldOfStudy) {
        super(socialSecurityNumber, name, email, fieldOfStudy);
    }

    @Override
    public void printEmployeeInfo() {
        System.out.println("=== Преподаватель ===");
        super.printEmployeeInfo();
    }
}



