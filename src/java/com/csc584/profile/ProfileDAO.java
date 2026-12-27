package com.csc584.profile;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProfileDAO {

    public int insert(ProfileBean p) throws SQLException {
        String sql = "INSERT INTO profiles (name, student_id, program, email, hobbies, intro) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getStudentId());
            ps.setString(3, p.getProgram());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getHobbies());
            ps.setString(6, p.getIntro());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : 0;
            }
        }
    }

    public ProfileBean findById(int id) throws SQLException {
        String sql = "SELECT * FROM profiles WHERE id = ?";
        try (Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public List<ProfileBean> search(String keyword, String program) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT * FROM profiles WHERE 1=1");
        List<String> params = new ArrayList<>();

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (name LIKE ? OR student_id LIKE ?)");
            String like = "%" + keyword.trim() + "%";
            params.add(like);
            params.add(like);
        }
        if (program != null && !program.trim().isEmpty()) {
            sql.append(" AND program = ?");
            params.add(program.trim());
        }
        sql.append(" ORDER BY name");

        List<ProfileBean> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setString(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }
        }
        return list;
    }

    public List<String> findPrograms() throws SQLException {
        List<String> list = new ArrayList<>();
        String sql = "SELECT DISTINCT program FROM profiles ORDER BY program";
        try (Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString(1));
            }
        }
        return list;
    }

    public boolean update(ProfileBean p) throws SQLException {
        String sql = "UPDATE profiles SET name=?, student_id=?, program=?, email=?, hobbies=?, intro=? "
                + "WHERE id=?";
        try (Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getStudentId());
            ps.setString(3, p.getProgram());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getHobbies());
            ps.setString(6, p.getIntro());
            ps.setInt(7, p.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM profiles WHERE id = ?";
        try (Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private ProfileBean map(ResultSet rs) throws SQLException {
        ProfileBean p = new ProfileBean();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setStudentId(rs.getString("student_id"));
        p.setProgram(rs.getString("program"));
        p.setEmail(rs.getString("email"));
        p.setHobbies(rs.getString("hobbies"));
        p.setIntro(rs.getString("intro"));
        return p;
    }
}
