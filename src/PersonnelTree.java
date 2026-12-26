import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/** Binary search tree of employees, ordered by employee number. */
public class PersonnelTree {

    public static class Employee {
        final int id;
        final String name;
        final int salary;
        private Employee left, right;

        Employee(int id, String name, int salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return id + " - " + name + " (" + salary + ")";
        }
    }

    private Employee root;

    /** Returns false if the number is already used. */
    public boolean add(int id, String name, int salary) {
        if (find(id) != null) return false;
        root = add(root, new Employee(id, name, salary));
        return true;
    }

    private Employee add(Employee node, Employee added) {
        if (node == null) return added;
        if (added.id < node.id) node.left = add(node.left, added);
        else node.right = add(node.right, added);
        return node;
    }

    public Employee find(int id) {
        Employee current = root;
        while (current != null && current.id != id) {
            current = id < current.id ? current.left : current.right;
        }
        return current;
    }

    public List<Employee> inOrder() {
        List<Employee> result = new ArrayList<>();
        inOrder(root, result);
        return result;
    }

    private void inOrder(Employee node, List<Employee> result) {
        if (node == null) return;
        inOrder(node.left, result);
        result.add(node);
        inOrder(node.right, result);
    }

    public List<Employee> preOrder() {
        List<Employee> result = new ArrayList<>();
        preOrder(root, result);
        return result;
    }

    private void preOrder(Employee node, List<Employee> result) {
        if (node == null) return;
        result.add(node);
        preOrder(node.left, result);
        preOrder(node.right, result);
    }

    public List<Employee> postOrder() {
        List<Employee> result = new ArrayList<>();
        postOrder(root, result);
        return result;
    }

    private void postOrder(Employee node, List<Employee> result) {
        if (node == null) return;
        postOrder(node.left, result);
        postOrder(node.right, result);
        result.add(node);
    }

    /** Visits the tree level by level with a queue. */
    public List<Employee> levelOrder() {
        List<Employee> result = new ArrayList<>();
        Queue<Employee> queue = new ArrayDeque<>();
        if (root != null) queue.add(root);
        while (!queue.isEmpty()) {
            Employee node = queue.poll();
            result.add(node);
            if (node.left != null) queue.add(node.left);
            if (node.right != null) queue.add(node.right);
        }
        return result;
    }
}
