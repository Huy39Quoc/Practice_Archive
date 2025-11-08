package fa25.SE190573.controller;

import fa25.SE190573.entity.users;
import fa25.SE190573.repository.usersRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginController {
    @Autowired
    private usersRepository usersRepository;

    @GetMapping({"/", "/login"})
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String email, @RequestParam String password, HttpSession session, RedirectAttributes redirect){
        users user = usersRepository.findByEmailAndPassword(email, password);
        if(user!=null){
            session.setAttribute("user", user);
            return "redirect:/home";
        }
        redirect.addFlashAttribute("error", "You don’t have permission to access this function!");
        return "redirect:/login";
    }
}
