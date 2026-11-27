package com.SinghCyberHygiene.ComercialSite.repo;

import com.SinghCyberHygiene.ComercialSite.model.QueryDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QueryRepository extends JpaRepository<QueryDetails, Integer> {

    List<QueryDetails> findAllById(int id);
}

    /*---- Is in Model View Controler ----/
    public static List saveQuery(QueryDetails queryDetails) throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/Demodb";
        String user = "postgres";
        String password = "7412";
        Connection connection = DriverManager.getConnection(url, user, password);
        System.out.println("connection done successfully ");

        System.out.println("Start saving");
        Statement statement = connection.createStatement();
        String sql = "select * from queryDetails ";
        String insert = "insert into queryDetails( name, email, title, queryType, priority, discription, gdprConsent, status, action, consentTimestamp, consentText, ipAddress, trackingId) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(insert);
        //ps.setInt(1, queryDetails.getQueryNo());
        ps.setString(1, queryDetails.getUserName());
        ps.setString(2, queryDetails.getEmail());
        ps.setString(3, queryDetails.getTitle());
        ps.setString(4, String.valueOf(queryDetails.getQueryType()));
        ps.setString(5, String.valueOf(queryDetails.getPriority()));
        ps.setString(6, queryDetails.getDiscription());
        String concent = String.valueOf(queryDetails.getgdprConsent());
        System.out.println("concent === "+ String.valueOf(queryDetails.getConsentTimestamp()));
        ps.setString(7, concent);
        ps.setString(8, queryDetails.getStatus());
        ps.setString(9, queryDetails.getAction());
        ps.setTimestamp(10, Timestamp.valueOf(queryDetails.getConsentTimestamp()));
        //ps.setString(10, String.valueOf(queryDetails.getConsentTimestamp()));
        ps.setString(11, queryDetails.getConsentText());
        ps.setString(12, queryDetails.getIpAddress());
        ps.setString(13, queryDetails.getTrackingId());

        ps.executeUpdate();
        // statement.execute(insert);

        ResultSet rs = statement.executeQuery(sql);

        while (rs.next()){

            //process the result
            System.out.print(rs.getInt(1) + " | ");
            System.out.print(rs.getString(2) + " | ");
            System.out.print(rs.getString(3) + " | ");
            System.out.println(rs.getString(4) + " | ");
            System.out.println(rs.getString(5) + " | ");
            System.out.println(rs.getString(6) + " | ");


        }
        // close connection
        connection.close();
        System.out.println("Connection close successfully ");

        //objUser.add(users);
        System.out.println("queryDetails Repository as testing  Collections.singletonList(rs) = - "+Collections.singletonList(rs));

        return Collections.singletonList(rs);

    }

    public static List<QueryDetails> getQueries() throws SQLException {
        List<QueryDetails> list = new ArrayList<>();
        System.out.println("In repository getAllQueries");
        String url = "jdbc:postgresql://localhost:5432/Demodb";
        String user = "postgres";
        String password = "7412";
        Connection connection = DriverManager.getConnection(url, user, password);
        System.out.println("connection done successfully ");

        System.out.println("Start Featching Data :- ");
        Statement statement = connection.createStatement();
        String sql = "select * from queryDetails ";
        ResultSet rs = statement.executeQuery(sql);

        while (rs.next()){
            QueryDetails p = new QueryDetails();

            //process the result
            p.setQueryNo(rs.getInt("id"));
            p.setUserName(rs.getString("name"));
            p.setEmail(rs.getString("email"));
            p.setTitle(rs.getString("title"));
            p.setQueryType(Collections.singletonList(rs.getString("queryType")));
            p.setPriority(Collections.singletonList(rs.getString("priority")));
            p.setDiscription(rs.getString("discription"));
            list.add(p);
        }
        // close connection
        connection.close();
        System.out.println("Connection close successfully ");


    return list;

    }


    public static List getSingleUserQueries(String userEmail) throws SQLException{
        List<QueryDetails> list = new ArrayList<>();
        System.out.println("In repository getAllQueries");
        String url = "jdbc:postgresql://localhost:5432/Demodb";
        String user = "postgres";
        String password = "7412";
        Connection connection = DriverManager.getConnection(url, user, password);
        System.out.println("connection done successfully ");

        System.out.println("Start Featching Data :- userEmail = "+ userEmail);

        //Statement statement = connection.createStatement();
        String sql = "select * from queryDetails where email = ?";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, userEmail);
        ResultSet rs = ps.executeQuery();

        while (rs.next()){
            QueryDetails p = new QueryDetails();

            //process the result
            p.setQueryNo(rs.getInt("id"));
            p.setUserName(rs.getString("name"));
            p.setEmail(rs.getString("email"));
            p.setTitle(rs.getString("title"));
            p.setQueryType(Collections.singletonList(rs.getString("queryType")));
            p.setPriority(Collections.singletonList(rs.getString("priority")));
            p.setDiscription(rs.getString("discription"));
            list.add(p);
        }
        // close connection
        connection.close();
        System.out.println("Connection close successfully ");


        return list;
    }*/

