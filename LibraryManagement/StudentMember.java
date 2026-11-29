package LibraryManagement;

class StudentMember extends LibraryMember {

    StudentMember(int id, String name) {
        super(id, name);
    }

    int calculateBorrowLimit() {
        return 3;
    }
}
