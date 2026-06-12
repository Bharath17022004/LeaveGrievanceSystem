package com.LeaveGrievanceSystem.DAO;

import java.sql.*;
import java.util.*;

import com.LeaveGrievanceSystem.Model.Leave;
import com.LeaveGrievanceSystem.Model.Grievance;
import com.LeaveGrievanceSystem.Utility.DBconn;

public class DashboardDAO {

	private Connection con;

	public DashboardDAO() throws Exception {
		con = new DBconn().getConnection();
	}

	// Leave Balance
	public int getLeaveBalance(int userId) throws SQLException {

		String sql = "SELECT leave_balance FROM users WHERE id=?";

		PreparedStatement ps = con.prepareStatement(sql);

		ps.setInt(1, userId);

		ResultSet rs = ps.executeQuery();

		if (rs.next()) {
			return rs.getInt("leave_balance");
		}

		return 0;
	}

	// Pending Leaves
	public int getPendingLeaves(int userId) throws SQLException {

		String sql = "SELECT COUNT(*) FROM leaves " + "WHERE user_id=? AND status='Pending'";

		PreparedStatement ps = con.prepareStatement(sql);

		ps.setInt(1, userId);

		ResultSet rs = ps.executeQuery();

		if (rs.next()) {
			return rs.getInt(1);
		}

		return 0;
	}

	// Total Grievances
	public int getGrievanceCount(int userId) throws SQLException {

		String sql = "SELECT COUNT(*) FROM grievances " + "WHERE user_id=?";

		PreparedStatement ps = con.prepareStatement(sql);

		ps.setInt(1, userId);

		ResultSet rs = ps.executeQuery();

		if (rs.next()) {
			return rs.getInt(1);
		}

		return 0;
	}

	// Recent Leave Activity
	public List<Leave> getRecentLeaves(int userId) throws SQLException {

		List<Leave> list = new ArrayList<>();

		String sql = "SELECT * FROM leaves " + "WHERE user_id=? " + "ORDER BY leave_id DESC LIMIT 3";

		PreparedStatement ps = con.prepareStatement(sql);

		ps.setInt(1, userId);

		ResultSet rs = ps.executeQuery();

		while (rs.next()) {

			Leave leave = new Leave();

			leave.setLeaveId(rs.getInt("leave_id"));
			leave.setLeaveType(rs.getString("leave_type"));
			leave.setStatus(rs.getString("status"));

			list.add(leave);
		}

		return list;
	}

	// Recent Grievances
	public List<Grievance> getRecentGrievances(int userId) throws SQLException {

		List<Grievance> list = new ArrayList<>();

		String sql = "SELECT * FROM grievances " + "WHERE user_id=? " + "ORDER BY grievance_id DESC LIMIT 3";

		PreparedStatement ps = con.prepareStatement(sql);

		ps.setInt(1, userId);

		ResultSet rs = ps.executeQuery();

		while (rs.next()) {

			Grievance g = new Grievance();

			g.setGrievanceId(rs.getInt("grievance_id"));
			g.setStatus(rs.getString("status"));

			list.add(g);
		}

		return list;
	}
}