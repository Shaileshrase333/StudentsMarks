package ExceptionHandling16July.StudentsMarks;

public class InvalidMarksException extends  Exception{
    InvalidMarksException(String msg) {
        super(msg);
    }
}
