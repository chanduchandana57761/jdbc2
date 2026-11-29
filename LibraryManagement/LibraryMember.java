package LibraryManagement;

abstract class LibraryMember {
    int memberId;
    String memberName;

    LibraryMember(int id, String name) {
        memberId = id;
        memberName = name;
    }

    abstract int calculateBorrowLimit();
}
