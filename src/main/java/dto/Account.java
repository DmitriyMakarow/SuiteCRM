package dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@AllArgsConstructor
@Getter
@Builder
public class Account {

    @Builder.Default
    private String name = "test";
    @Builder.Default
    private String phone = "";
    @Builder.Default
    private String fax = "";
    @Builder.Default
    private String website = "";
    @Builder.Default
    private String street1 = "";
    @Builder.Default
    private String street2 = "";
    @Builder.Default
    private String city1 = "";
    @Builder.Default
    private String city2 = "";
    @Builder.Default
    private String region1 = "";
    @Builder.Default
    private String region2 = "";
    @Builder.Default
    private String postalCode1 = "";
    @Builder.Default
    private String postalCode2 = "";
    @Builder.Default
    private String country1 = "";
    @Builder.Default
    private String country2 = "";
    @Builder.Default
    private String employees = "";
    @Builder.Default
    private String type = "";
    @Builder.Default
    private String industry = "";
    @Builder.Default
    private String optedOut = "";
    @Builder.Default
    private String invalid = "";
    @Builder.Default
    private String description = "";
    @Builder.Default
    private String annualRevenue = "";
}
