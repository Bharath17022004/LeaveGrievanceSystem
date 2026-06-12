package com.LeaveGrievanceSystem.DAO;


import java.util.List;
import com.LeaveGrievanceSystem.Model.Grievance;
import com.LeaveGrievanceSystem.Model.Leave;
import com.LeaveGrievanceSystem.Model.User;

public interface UserDAOImpl {

    boolean register(User user);

    User login(String email, String password);

    User getUserById(int id);

    boolean updateLeaveBalance(int userId,int balance);
    
    

    // Leave Management

    boolean applyLeave(Leave leave);

    List<Leave> getLeaveHistory(int userId);

    Leave getLeaveById(int leaveId);

    boolean updateLeaveStatus(int leaveId, String status);



    // Grievance Management

    boolean raiseGrievance(Grievance grievance);


    Grievance getGrievanceById(int grievanceId);

    boolean updateGrievanceStatus(int grievanceId, String status);



    // Admin Dashboard

    List<Leave> getAllLeaves();

    List<Grievance> getAllGrievances();

    List<User> getAllUsers();
    
    boolean approveLeave(int leaveId) ;
    boolean rejectLeave(int leaveId);
    List<Leave> getPendingLeaves();

}