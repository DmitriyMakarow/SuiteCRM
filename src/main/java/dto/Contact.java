package dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@AllArgsConstructor
@Getter
@Builder
public class Contact {

    @Builder.Default
    private String salutation = "";
    @Builder.Default
    private String firstName = "";
    @Builder.Default
    private String lastName = "test";
    @Builder.Default
    private String officePhone = "";
    @Builder.Default
    private String mobile = "";
    @Builder.Default
    private String jobTitle = "";
    @Builder.Default
    private String department = "";
    @Builder.Default
    private String fax = "";
    @Builder.Default
    private String accountName = "";
    @Builder.Default
    private String optedOut = "";
    @Builder.Default
    private String invalid = "";
    @Builder.Default
    private String address = "";
    @Builder.Default
    private String otherAddress = "";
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
    private String description = "";
    @Builder.Default
    private String partner = "";
}
