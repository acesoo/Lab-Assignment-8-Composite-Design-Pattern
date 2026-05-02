import java.util.ArrayList;
import java.util.List;

interface EducationalUnit {
    void displayDetails(String indent);
    int getStudentCount();
    double getBudget();
}

class CompositeUnit implements EducationalUnit {
    protected String name;
    protected List<EducationalUnit> children = new ArrayList<>();

    public CompositeUnit(String name) { this.name = name; }

    public void add(EducationalUnit unit) { children.add(unit); }

    @Override
    public void displayDetails(String indent) {
        System.out.println(indent + "+ " + name);
        for (EducationalUnit child : children) {
            child.displayDetails(indent + "  ");
        }
    }

    @Override
    public int getStudentCount() {
        return children.stream().mapToInt(EducationalUnit::getStudentCount).sum();
    }

    @Override
    public double getBudget() {
        return children.stream().mapToDouble(EducationalUnit::getBudget).sum();
    }
}