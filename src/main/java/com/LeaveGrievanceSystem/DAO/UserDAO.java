package com.LeaveGrievanceSystem.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

import com.LeaveGrievanceSystem.Model.Grievance;
import com.LeaveGrievanceSystem.Model.Leave;
import com.LeaveGrievanceSystem.Model.User;
import com.LeaveGrievanceSystem.Utility.DBconn;

public class UserDAO implements UserDAOImpl {

	Connection con = new DBconn().getConnection();

	@Override
	public boolean register(User user) {
		int row = 0;
		String InsertQuery = "insert into users (name,email,password,role,leave_balance) values (?,?,?,?,?)";

		try {
			PreparedStatement ps = con.prepareStatement(InsertQuery);
			ps.setString(1, user.getName());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getPassword());
			ps.setString(4, user.getRole());
			ps.setInt(5, user.getLeaveBalance());

			row = ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (row > 0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public User login(String email, String password) {

		String loginQuery = "select * from users where email=? and password=?";
		
		try {
			PreparedStatement ps = con.prepareStatement(loginQuery);

			ps.setString(1, email);
			ps.setString(2, password);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				User user = new User();

				user.setName(rs.getString("name"));
				user.setEmail(rs.getString("email"));
				user.setId(rs.getInt("id"));
				user.setRole(rs.getString("role"));
				user.setLeaveBalance(rs.getInt("leave_balance"));

				return user;
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	@Override
	public User getUserById(int id) {

		
		try {

		    String sql = "SELECT * FROM users WHERE id = ?";

		    PreparedStatement ps = con.prepareStatement(sql);

		    ps.setInt(1, id);

		    ResultSet rs = ps.executeQuery();

		    if (rs.next()) {

		        User user = new User();

		        user.setId(rs.getInt("id"));
		        user.setName(rs.getString("name"));
		        user.setEmail(rs.getString("email"));
		        user.setPassword(rs.getString("password"));
		        user.setRole(rs.getString("role"));
		        user.setLeaveBalance(rs.getInt("leave_balance"));

		        return user;
		    }

		} catch (SQLException e) {
		    e.printStackTrace();
		}

		return null;
		

		}


	
	@Override
	public boolean updateLeaveBalance(int userId, int balance) {

	    try {

	        PreparedStatement ps = con.prepareStatement(
	                "update users set leave_balance=? where id=?");

	        ps.setInt(1, balance);
	        ps.setInt(2, userId);

	        return ps.executeUpdate() > 0;

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return false;
	}
	
	
	

	@Override
	public boolean applyLeave(Leave leave) {

	    String query =
	            "insert into leaves(user_id,leave_type,from_date,to_date,reason,status) "
	            + "values(?,?,?,?,?,?)";

	    try {

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setInt(1, leave.getUserId());
	        ps.setString(2, leave.getLeaveType());
	        ps.setString(3, leave.getFromDate());
	        ps.setString(4, leave.getToDate());
	        ps.setString(5, leave.getReason());
	        ps.setString(6, leave.getStatus());

	        return ps.executeUpdate() > 0;

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return false;
	}
	
	
	
	@Override
	public List<Leave> getLeaveHistory(int userId) {

	    List<Leave> leaves = new ArrayList<>();

	    try {

	        PreparedStatement ps =
	                con.prepareStatement(
	                        "select * from leaves where user_id=?");

	        ps.setInt(1, userId);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            Leave leave = new Leave();

	            leave.setLeaveId(rs.getInt("leave_id"));
	            leave.setUserId(rs.getInt("user_id"));
	            leave.setLeaveType(rs.getString("leave_type"));
	            leave.setFromDate(rs.getString("from_date"));
	            leave.setToDate(rs.getString("to_date"));
	            leave.setReason(rs.getString("reason"));
	            leave.setStatus(rs.getString("status"));

	            leaves.add(leave);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return leaves;
	}
	
	
	
	

	@Override
	public Leave getLeaveById(int leaveId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean updateLeaveStatus(int leaveId, String status) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean raiseGrievance(Grievance grievance) {

	    String query =
	            "insert into grievances(user_id,subject,description,status)"
	            + " values(?,?,?,?)";

	    try {

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setInt(1, grievance.getUserId());
	        ps.setString(2, grievance.getSubject());
	        ps.setString(3, grievance.getDescription());
	        ps.setString(4, grievance.getStatus());

	        return ps.executeUpdate() > 0;

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return false;
	}
	
	
	

	

	@Override
	public Grievance getGrievanceById(int grievanceId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean updateGrievanceStatus(int grievanceId, String status) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<Leave> getAllLeaves() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Grievance> getAllGrievances() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<User> getAllUsers() {

	    List<User> users = new ArrayList<>();

	    try {

	        PreparedStatement ps =
	                con.prepareStatement(
	                        "select * from users");

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            User user = new User();

	            user.setId(rs.getInt("id"));
	            user.setName(rs.getString("name"));
	            user.setEmail(rs.getString("email"));
	            user.setRole(rs.getString("role"));
	            user.setLeaveBalance(
	                    rs.getInt("leave_balance"));

	            users.add(user);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return users;
	}




public boolean approveLeave(int leaveId) {

    try {

        PreparedStatement ps = con.prepareStatement(
            "UPDATE leaves SET status='Approved' WHERE leave_id=?"
        );

        ps.setInt(1, leaveId);

        return ps.executeUpdate() > 0;

    } catch(Exception e) {
        e.printStackTrace();
    }

    return false;
}


public boolean rejectLeave(int leaveId) {

    try {

        PreparedStatement ps = con.prepareStatement(
            "UPDATE leaves SET status='Rejected' WHERE leave_id=?"
        );

        ps.setInt(1, leaveId);

        return ps.executeUpdate() > 0;

    } catch(Exception e) {
        e.printStackTrace();
    }

    return false;
}

public List<Leave> getPendingLeaves() {

    List<Leave> leaves = new ArrayList<>();

    try {

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM leaves WHERE status='Pending'"
        );

        ResultSet rs = ps.executeQuery();

        while(rs.next()) {

            Leave leave = new Leave();

            leave.setLeaveId(rs.getInt("leave_id"));
            leave.setUserId(rs.getInt("user_id"));
            leave.setLeaveType(rs.getString("leave_type"));
            leave.setFromDate(rs.getString("from_date"));
            leave.setToDate(rs.getString("to_date"));
            leave.setReason(rs.getString("reason"));
            leave.setStatus(rs.getString("status"));

            leaves.add(leave);
        }

    } catch(Exception e) {
        e.printStackTrace();
    }

    return leaves;
}
}