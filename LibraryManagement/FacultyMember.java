package LibraryManagement;

class FacultyMember extends LibraryMember {

    FacultyMember(int id, String name) {
        super(id, name);
    }

    int calculateBorrowLimit() {
        return 5;
    }
}
