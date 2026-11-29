package ExamManagement;

public interface ResultOperations {
    void insertResult(StudentResult s) throws Exception;

    void retrieveResult(int studentId) throws Exception;

    void updateMarks(int resultId, int marks) throws Exception;
}
