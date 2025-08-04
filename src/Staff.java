import iStaff.iStaff;

public abstract class Staff implements iStaff {
    protected int staffNumber;
    protected String staffLocation;

        // Constructor
    public Staff(int staffNumber, String staffLocation) {
        this.staffNumber = staffNumber;
        this.staffLocation = staffLocation;
    }
        // Getters
        @Override
        public int getStaffNumber() {
            return staffNumber;
        }
        @Override
        public String getStaffLocation() {
            return staffLocation;
        }
        // Abstract method to get the hiring process status
        @Override
        public abstract String getStaffHiringProcess();
    }
