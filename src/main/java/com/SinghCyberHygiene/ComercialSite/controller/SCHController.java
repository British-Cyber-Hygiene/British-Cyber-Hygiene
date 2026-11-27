package com.SinghCyberHygiene.ComercialSite.controller;

import com.SinghCyberHygiene.ComercialSite.model.QueryDetails;
import com.SinghCyberHygiene.ComercialSite.model.Users;
import com.SinghCyberHygiene.ComercialSite.service.queryService;
import com.SinghCyberHygiene.ComercialSite.service.userService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import static tools.jackson.databind.type.LogicalType.Map;

@Controller
public class SCHController {

    @Autowired
    private userService userService;

    @Autowired
    private queryService queryService;

    @RequestMapping({"/", "home"})
    public String home(){
        return "index";
    }


    @SneakyThrows
    @RequestMapping("singleUserDetail")
    public String updateQuery(Model model) {
        System.out.println("just start testing");
        int  queryNo = 1;
        List<QueryDetails> query = queryService.getSingleUserQuery(queryNo);
        model.addAttribute("query", query);
        System.out.println("Queries ------- "+query);
        System.out.println(" ----singleUserDetail print model = "+ model);
        //model.addAttribute("updateQuery");
        return "userQueryDetails";
    }
    @SneakyThrows
    @PostMapping("/handleForm")
    public  String handleSubmitForm(@RequestParam String name, @RequestParam String email, @RequestParam String password, Users user, Model model){
        System.out.println("user name and password = "+ name + " & "+email+" and pass = "+ password);
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        userService.saveUser(user);
        System.out.println(" User = class - " + user);
        model.addAttribute("name", name);
        return "deshboard";
        //return "redirect:/addQuery";
    }
    @RequestMapping("/addQuery")
    public String addNewQuery(Model model){
        System.out.println("Add query method test getUser just a METHOD" );
        List<Users> users = userService.getUser();
        Users name = users.getFirst();
        System.out.println(" user getting " + users + " Name " + name);
        model.addAttribute("name",name.getName());
        return "addQuery";
    }

    @RequestMapping("/loginForm")
    public String login(@RequestParam String email, Model model){
        System.out.println("login method test at start");
        List<Users> users = userService.getUserByEmail(email);
        for (Users u : users){
            System.out.println(" user getting for loginforms in for loop " + users + " First Name " + u.getName());
            model.addAttribute("name",u.getName());
            model.addAttribute("id" ,u.getId());
            model.addAttribute("email",email);
            System.out.println("login method test at end of loop");
            return "deshboard";
        }
        System.out.println("login method only return time");
        return "deshboard";
    }
    @GetMapping("/queryDetailsById/{id}")
    public String userQueryDetailsById(@PathVariable("id") int id, Model model) {
        System.out.println("Id------"+id);
        id =id+31;
        System.out.println("controll in show queries Details By id "+id);
        List<QueryDetails> object = queryService.queryDetailsById(id);
        System.out.println("by id is ready");
        for (Object queryDetailsList: object ){

            System.out.println("controll in show queries Details By id in side a loop "+ queryDetailsList);
            model.addAttribute("queryDetailsList", queryDetailsList);
            System.out.println(" user Query Detail method test in controller queryDetailsList by id = "+ object);
            return "showQueryDetails";

        }
        model.addAttribute("queryDetailsList", object);
        System.out.println(" Query Detail method test in controller queryDetailsList by email = "+ object);
        return "showQueryDetails";
    }




    @RequestMapping("/signUp")
    public String saveUser() {
        System.out.println("SignUp method test");
        return "signUp";
    }

    @RequestMapping("/jvm")
    public String jvm() {
        System.out.println("SignUp method test");
        return "jvm";
    }
    @RequestMapping("/freeQuote")
    public String freeQuote() {
        System.out.println("freeQuote method test");
        return "freeQuote";
    }

    @RequestMapping("/view")
    public String view() {
        System.out.println("view method test");
        return "view";
    }

    @RequestMapping("/about")
    public String about(){
            System.out.println("about at controler");
            return "about";
    }
    @RequestMapping("/services")
    public String services(){
        System.out.println("services at controller");
        return "services";
    }

    @RequestMapping("/service")
    public String service(){
        System.out.println("service at controller");
        return "service";
    }


    @RequestMapping("/ComboServicies")
    public String ComboServicies(){
        System.out.println("ComboServicies at controller");
        return "ComboServicies";

    }
    @RequestMapping("/webSiteDevelopment")
    public String webSiteDevelopment(){
        System.out.println("webSiteDevelopment at controller");
        return "webSiteDevelopment";
    }

    @RequestMapping("/contact")
    public String contact() {
        System.out.println("contact at controller");
        return "contact";
    }
    @RequestMapping("/queryDetail")
    public String queryDetail() {
        System.out.println("queryDetail method test");
        return "queryDetail";

    }

    private final JavaMailSender mailSender;

    public SCHController(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }
    @SneakyThrows
    @RequestMapping("/queryDetailHandle")
    public String queryDetail(@RequestParam String name, @RequestParam String email,@RequestParam String phone, @RequestParam String title, @RequestParam String discription,
                              @RequestParam(value = "queryType", required = false) String queryType,
                              @RequestParam(value = "priority", required = false) String priority,

                              QueryDetails queryDetails, HttpServletRequest request) {

        System.out.println("name" + name);

        String referenceCode = "SCH-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        queryDetails.setReferenceCode(referenceCode);

        try {
            // 1️⃣ Email to CUSTOMER
            org.springframework.mail.SimpleMailMessage message = new SimpleMailMessage();

            message.setFrom("parminderbaath1992@gmail.com");
            String formattedDateTime = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));

            String subject = "✅ Your Request Received — Singh Cyber Hygiene";

            String body = """
        Dear %s,
        
        Thank you for contacting Singh Cyber Hygiene!
        
        📅 Requested on: %s
        
        Your Details:
        ───────────────────────
        Name: %s
        Address: %s
        Reference Code: %s
        ───────────────────────
        
        We have received your request and will contact you shortly
        to arrange a convenient time for our conversation.
        
        Best regards,
        Singh Cyber Hygiene Team
        📞 07491103045
        📧 singhcyberhygiene@gmail.com
        """.formatted(email, formattedDateTime, name, title, referenceCode);
            //emailService.sendCustomerEmail(email,name,postcode,code);
            message.setTo(email);
            message.setSubject(subject);
            message.setText(body);
            System.out.println("End---1");
            mailSender.send(message);



            // 2️⃣ Email to YOU (business owner)
            org.springframework.mail.SimpleMailMessage message2 = new SimpleMailMessage();
            System.out.println("Start---2");
            String subject2 = "🔔 NEW REQUEST — " + name;
            String mailFrom = "singhcyberhygiene@gmail.com";

            String body2 = """
        NEW CUSTOMER REQUEST RECEIVED
        
        📅 Date/Time: %s
        
        Name: %s
        Phone: %s
        Email: %s
        Address: %s
        Code: %s
        
        Please follow up as soon as possible.
        """.formatted(formattedDateTime, name, phone, mailFrom, title, referenceCode);
            System.out.println("middle----------2 mailFrom= "+mailFrom);
            message2.setTo(mailFrom);
            message2.setSubject(subject2);
            message2.setText(body2);
            mailSender.send(message2);
            System.out.println("=======================complete");

        } catch (Exception e) {
            return e.getMessage();
        }

        boolean concentGDPR = true;
        boolean setConsentgiven = true;
        System.out.println("query Detail method test on SCH Controller = " );
        queryDetails.setName(name);
        queryDetails.setEmail(email);
        //queryDetails.setPhone(phone);
        queryDetails.setTitle(title);
        queryDetails.setDiscription(discription);
        queryDetails.setQuerytype(queryType);   // ✅ Saved as: "Technical,Security"
        queryDetails.setPriority(priority);     // ✅ Saved as: "High"
        queryDetails.setGdprconsent(String.valueOf(concentGDPR));
        //queryDetails.setConsentgiven(setConsentgiven);
        if (email != null){
            queryDetails.setConsentTimestamp(LocalDateTime.now());
            queryDetails.setConsentText("I agree to my data being processed to respond to my enquiry.");
            queryDetails.setIpAddress(request.getRemoteAddr());
            queryDetails.setTrackingId(UUID.randomUUID().toString());
            System.out.println("End consent is given");
        }

        System.out.println(" User = class -queryDetails going to be save in database " + queryDetails);
        queryService.saveQuery(queryDetails);
        //com.SinghCyberHygiene.ComercialSite.service.queryService.saveQuery(queryDetails);

        return "redirect:/showQueryDetails";

    }

    @RequestMapping("/showQueryDetails")
    public String showQueryDetails(Model model) {
        System.out.println("controll in show queries Details ");
        List<QueryDetails> queryDetailsList = queryService.getAllQueries();
        model.addAttribute("queryDetailsList", queryDetailsList);
        System.out.println("Show Query Detail method test in controller queryDetailsList = "+ queryDetailsList);
        return "showQueryDetails";
    }
    @RequestMapping("/queryShowDetail")
    public String queryShowDetail(){
        System.out.println("queryShowDetail method at controller");
        return "queryShowDetail";
    }

    @RequestMapping("/MyQueryDetails")
    public String MyQueryDetails() {
        System.out.println("queryShowDetail method at controller");
        return "MyQueryDetails";
    }
    @RequestMapping("/deshboard")
    public String deshboard(){
        System.out.println("deshboard method at controller");
        return "deshboard";

    }
    @RequestMapping("/privacy_policy")
    public String secondIndex() {
        System.out.println("privacy_policy method at controller");
        return "privacy_policy";

    }

    @RequestMapping("/queryShowDetails")
    public String queryShowDetails() {
        System.out.println("queryShowDetails method at controller");
        return "queryShowDetails";
        }

    @RequestMapping("/signUps")
    public String signUps() {
        System.out.println("signUp method at controller");
        return "signUp";
    }

    @RequestMapping("/singleUserDetaile")
    public String singleUserDetaile() {
        System.out.println("singleUserDetail method at controller");
        return "singleUserDetail";
    }

    @RequestMapping("/cyberSecurity")
    public String cyberSecurity() {
        System.out.println("cyberSecurity method at controller");
        return "cyberSecurity";
    }

    @RequestMapping("/career")
    public String career() {
        System.out.println("MyQueryDetails method at controller");
        return "career";
    }


    @RequestMapping("/awareness")
    public String awareness() {
        System.out.println("awareness method at controller");
        return "awareness";
    }

    /*
    // ✅ SAVE NEW QUERY — COMPLETE METHOD
    // ==============================================
    @PostMapping("/saveQuery")
    public String saveQuery(
            // ✅ SELECTED CHECKBOX VALUES come as List
            @RequestParam(value = "queryType", required = false) List<String> queryTypeList,
            @RequestParam(value = "priority", required = false) List<String> priorityList,
            // ✅ ALL OTHER FORM FIELDS
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String title,
            @RequestParam String discription,
            @RequestParam boolean gdprconsent,
            @RequestParam boolean consentgiven,
            @RequestParam(required = false) String consentText,
            @RequestParam(required = false) String ipAddress,
            @RequestParam(required = false) String trackingId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String action,
            Model model) {
        // ==============================================
        // ✅ CONVERT LIST → DATABASE-READY STRING
        // ==============================================
        String queryTypeStr = "";
        String priorityStr = "";
        if (queryTypeList != null && !queryTypeList.isEmpty()) {
            queryTypeStr = String.join(",", queryTypeList);
        }
        if (priorityList != null && !priorityList.isEmpty()) {
            priorityStr = String.join(",", priorityList);
        }
        // ==============================================
        // ✅ CREATE OBJECT & SET ALL VALUES
        // ==============================================
        QueryDetails query = new QueryDetails();

        // Auto-generated ID — leave it zero or let DB generate
        // query.setId(id); // ← uncomment if you manually assign IDs

        query.setName(name);
        query.setEmail(email);
        query.setTitle(title);
        query.setDiscription(discription);
//        query.setQueryType(queryTypeStr);   // ✅ Saved as: "Technical,Security"
  //      query.setPriority(priorityStr);     // ✅ Saved as: "High"
    //    query.setGdprconsent(gdprconsent);
      //  query.setConsentgiven(consentgiven);
        query.setConsentText(consentText);
        query.setConsentTimestamp(LocalDateTime.now()); // ✅ Auto-saves current time
        query.setIpAddress(ipAddress);
        query.setTrackingId(trackingId);
        query.setStatus(status != null ? status : "Pending"); // Default status
        query.setAction(action);
        // ==============================================
        // ✅ SAVE TO DATABASE
        // ==============================================

        /////////repo.save(query);

        // ✅ Print confirmation in console
        System.out.println("✅ QUERY SAVED SUCCESSFULLY!");
        System.out.println("   Name: " + name);
        System.out.println("   Types: " + queryTypeStr);
        System.out.println("   Priority: " + priorityStr);
        // ✅ Go back to list page
        return "redirect:/queries";
    }*/

}
