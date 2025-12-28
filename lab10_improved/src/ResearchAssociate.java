import java.util.ArrayList;
import java.util.List;

/**
 * Класс ResearchAssociate - научный сотрудник
 * Наследуется от Employee
 */
public class ResearchAssociate extends Employee {
    private String fieldOfStudy; // Область исследований
    private List<Institute> institutes; // Список кафедр, на которых работает сотрудник
    private List<Participation> participations; // Список участий в проектах (через ассоциативный класс)
    private List<Course> courses; // Список курсов, которые ведет сотрудник

    /**
     * Конструктор научного сотрудника
     * @param socialSecurityNumber номер социального страхования
     * @param name имя сотрудника
     * @param email электронная почта
     * @param fieldOfStudy область исследований
     */
    public ResearchAssociate(int socialSecurityNumber, String name, String email, String fieldOfStudy) {
        super(socialSecurityNumber, name, email);
        this.fieldOfStudy = fieldOfStudy;
        this.institutes = new ArrayList<>();
        this.participations = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    // Геттеры и сеттеры
    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    public void setFieldOfStudy(String fieldOfStudy) {
        this.fieldOfStudy = fieldOfStudy;
    }

    public List<Institute> getInstitutes() {
        return institutes;
    }

    public List<Participation> getParticipations() {
        return participations;
    }

    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Добавляет кафедру к списку кафедр сотрудника
     * @param institute кафедра
     */
    public void addInstitute(Institute institute) {
        if (institute != null && !institutes.contains(institute)) {
            institutes.add(institute);
        }
    }

    /**
     * Добавляет участие в проекте (через ассоциативный класс Participation)
     * @param participation участие в проекте
     */
    public void addParticipation(Participation participation) {
        if (participation != null && !participations.contains(participation)) {
            participations.add(participation);
        }
    }

    /**
     * Добавляет проект к списку проектов сотрудника
     * @param project проект
     * @param hoursWorked количество отработанных часов
     */
    public void addProjectToResearcher(Project project, int hoursWorked) {
        if (project != null) {
            Participation participation = new Participation(this, project, hoursWorked);
            addParticipation(participation);
        }
    }

    /**
     * Добавляет курс к списку курсов сотрудника
     * @param course курс
     */
    public void addCourse(Course course) {
        if (course != null && !courses.contains(course)) {
            courses.add(course);
        }
    }

    /**
     * Получает список проектов из participations
     * @return список проектов
     */
    public List<Project> getProjects() {
        List<Project> projects = new ArrayList<>();
        for (Participation participation : participations) {
            if (participation.getProject() != null) {
                projects.add(participation.getProject());
            }
        }
        return projects;
    }

    @Override
    public void printEmployeeInfo() {
        System.out.println("=== Научный сотрудник ===");
        super.printEmployeeInfo();
        System.out.println("Область исследований: " + fieldOfStudy);
        
        // Вывод информации о кафедрах
        if (!institutes.isEmpty()) {
            System.out.println("\nКафедры:");
            for (Institute institute : institutes) {
                System.out.println("  - " + institute.getName() + " (" + institute.getAddress() + ")");
            }
        }
        
        // Вывод информации о проектах
        if (!participations.isEmpty()) {
            System.out.println("\nПроекты:");
            for (Participation participation : participations) {
                Project project = participation.getProject();
                if (project != null) {
                    System.out.println("  - " + project.getName() + 
                                     " (отработано часов: " + participation.getHoursWorked() + ")");
                }
            }
        }
        
        // Вывод информации о курсах
        if (!courses.isEmpty()) {
            System.out.println("\nКурсы:");
            for (Course course : courses) {
                System.out.println("  - " + course.getName() + 
                                 " (ID: " + course.getCourseId() + 
                                 ", часов в неделю: " + course.getWeeklyHours() + ")");
            }
        }
    }
}



