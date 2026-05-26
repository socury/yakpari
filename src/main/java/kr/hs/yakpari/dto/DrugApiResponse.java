package kr.hs.yakpari.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DrugApiResponse {

    @JsonProperty("body")
    private Body body;

    @JsonProperty("header")
    private Header header;

    @Getter
    @Setter
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Header {
        @JsonProperty("resultCode")
        private String resultCode;
        @JsonProperty("resultMsg")
        private String resultMsg;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Body {
        @JsonProperty("pageNo")
        private Integer pageNo;
        @JsonProperty("numOfRows")
        private Integer numOfRows;
        @JsonProperty("totalCount")
        private Integer totalCount;
        @JsonProperty("items")
        private List<DrugItem> items;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class DrugItem {
        @JsonProperty("itemSeq")
        private String itemSeq;
        @JsonProperty("itemName")
        private String itemName;
        @JsonProperty("entpName")
        private String entpName;
        @JsonProperty("efcyQesitm")
        private String efcyQesitm;
        @JsonProperty("useMethodQesitm")
        private String useMethodQesitm;
        @JsonProperty("atpnWarnQesitm")
        private String atpnWarnQesitm;
        @JsonProperty("atpnQesitm")
        private String atpnQesitm;
        @JsonProperty("intrcQesitm")
        private String intrcQesitm;
        @JsonProperty("seQesitm")
        private String seQesitm;
        @JsonProperty("depositMethodQesitm")
        private String depositMethodQesitm;
        @JsonProperty("openDe")
        private String openDe;
        @JsonProperty("updateDe")
        private String updateDe;
        @JsonProperty("itemImage")
        private String itemImage;
        @JsonProperty("bizrno")
        private String bizrno;
    }
}
