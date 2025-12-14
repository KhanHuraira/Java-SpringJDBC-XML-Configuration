package com.SpringJDBC;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.SpringJDBC.RM.RowMapperImpl;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "App start" );
        
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("com/SpringJDBC/config.xml");
        
        JdbcTemplate jdbcTemplate = applicationContext.getBean("JDBCTemplate", JdbcTemplate.class);
        
	        // Create / Insert
//	        jdbcTemplate.update("insert into student values(106, 'Majid', 'Aurangabad')");
//	        jdbcTemplate.update("insert into student values(?, ?, ?)", 104, "Suhail", "Pune");
//        	System.out.println("student inserted");
        
        	// Read / Fetch
        	// Single object
        
        			RowMapper<Student> rowMapperImpl = new RowMapperImpl();
        		//Method 1: By creating implementation class of RowMapper interface
//        			Student s = jdbcTemplate.queryForObject("select * from student where id=?", rowMapperImpl,101);
//        			System.out.println(s);
        
        		//Method 2: By creating annonymous inner class of RowMapper interface
//        			Student s = jdbcTemplate.queryForObject("select * from student where id=?", new RowMapper<Student>() {
//						@Override
//						public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
//							Student s = new Student();
//								s.setId(rs.getInt(1));
//								s.setName(rs.getString(2));
//								s.setCity(rs.getString(3));
//							return s;
//						}
//        			},101);
//        			System.out.println(s);
        	
        	// All Objects
        			
//        			List<Student> list = jdbcTemplate.query("select * from student", rowMapperImpl);
//        			
//        			for(Student s : list) {
//        				System.out.println(s);
//        			}
        		
        
        	// Update 
//        	jdbcTemplate.update("update student set city='kalyan' where id=101; ");
//        	jdbcTemplate.update("update student set city=? where id=?", "kanpur", 101);
//        	System.out.println("student updated");
        
    		// Remove / Delete
//    		jdbcTemplate.execute("delete from student where id=104");
//    		jdbcTemplate.update("delete from student where id=?", 106);
//    		System.out.println("student deleted");
        
    }
}
