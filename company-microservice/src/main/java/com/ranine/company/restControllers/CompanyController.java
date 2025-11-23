package com.ranine.company.restControllers;


import com.ranine.company.config.Configuration;
import com.ranine.company.dto.CompanyDto;
import com.ranine.company.service.CompanyService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/companies")

public class CompanyController {
    private CompanyService companyService;

//    @Value("${build.version}")
//    private String buildVersion;
//
//    @Autowired
//    Configuration configuration;

    public CompanyController(CompanyService companyService){

        this.companyService = companyService;
    }

    @GetMapping("{code}")
    public ResponseEntity<CompanyDto> getComByCode(@PathVariable("code") String code )
    {
        return  new ResponseEntity<CompanyDto>(
                companyService.getCompanyByCode(code), HttpStatus.OK);
    }

//    @GetMapping("/version")
//    public ResponseEntity<String> version()
//    {
//        return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
//    }
//
//    @GetMapping("/author")
//    public ResponseEntity<String> retrieveAuthorInfo() {
//        return ResponseEntity.status(HttpStatus.OK)
//                .body(configuration.getName()+" "+configuration.getEmail() );
//    }
}
