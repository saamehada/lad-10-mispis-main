import java.util.Date;

/**
 * Класс Project - научный проект
 * Имеет состояния: PLANNING, IN_PROGRESS, COMPLETED
 */
public class Project {
    // Состояния проекта для State Machine Diagram
    public enum ProjectState {
        PLANNING,      // Планирование
        IN_PROGRESS,   // В работе
        COMPLETED      // Завершён
    }
    
    private String name;
    private Date startDate;
    private Date endDate;
    private ProjectState state; // Текущее состояние проекта

    /**
     * Конструктор проекта
     * @param name название проекта
     * @param startDate дата начала
     * @param endDate дата окончания
     */
    public Project(String name, Date startDate, Date endDate) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.state = ProjectState.PLANNING; // Начальное состояние
    }
    
    /**
     * Переход в состояние "В работе"
     */
    public void start() {
        if (state == ProjectState.PLANNING) {
            this.state = ProjectState.IN_PROGRESS;
        }
    }
    
    /**
     * Переход в состояние "Завершён"
     */
    public void complete() {
        if (state == ProjectState.IN_PROGRESS) {
            this.state = ProjectState.COMPLETED;
        }
    }
    
    /**
     * Получить текущее состояние проекта
     */
    public ProjectState getState() {
        return state;
    }
    
    /**
     * Проверка, достигнута ли дата начала
     */
    public boolean isStartDateReached(Date currentDate) {
        return currentDate.after(startDate) || currentDate.equals(startDate);
    }
    
    /**
     * Проверка, достигнута ли дата окончания
     */
    public boolean isEndDateReached(Date currentDate) {
        return currentDate.after(endDate) || currentDate.equals(endDate);
    }

    // Геттеры и сеттеры
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    @Override
    public String toString() {
        return "Project{" +
                "name='" + name + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                '}';
    }
}



