package com.coding.vehicle.pojo;

import com.fasterxml.jackson.annotation.JsonSetter;

public class GetSubscriberInfo {

	private String EMAIL_ADDR;
	private String USER_ID; 
	private String MOBILE_NUMBER;
	private String errorNo;
	private String errorMessage;
	private String SUBSCRIBER_TYPE;
	private String SEC_ADDRESS;
	private String SEC_PHONE_NUM;
	private String SUB_AREA;
	private String ACCOUNTNO;
	private String STREET_ADDR;
	private String PREVIOUSDUE;
	private String BILL_NO;
	private String CITY;;
	private String COUNTRY;
	private String PLAN_ID;
	private String CURRENT_INVOICE;
	private String DUE_T;
	private String ACCOUNT_PERIOD;
	private String BILL_DATE;
	private String FULLNAME;
	private String CELLULAR_PHONE_NUM;
	private String STATE;
	private String Package_STATUS;
	private String TOTAL_DUE;
	private String transactionId;
	private String POSTAL_CODE;
	private String METRO_AREA;
	private String BRANCH;
	private UserNameToken UserNameToken;
	
	
	
	public UserNameToken getUserNameToken() {
		return UserNameToken;
	}
	
	@JsonSetter("UserNameToken")
	public void setUserNameToken(UserNameToken userNameToken) {
		UserNameToken = userNameToken;
	}
	public String getEMAIL_ADDR() {
		return EMAIL_ADDR;
	}
	public void setEMAIL_ADDR(String eMAIL_ADDR) {
		EMAIL_ADDR = eMAIL_ADDR;
	}
	public String getUSER_ID() {
		return USER_ID;
	}
	@JsonSetter("USER_ID")
	public void setUSER_ID(String uSER_ID) {
		USER_ID = uSER_ID;
	}
	public String getMOBILE_NUMBER() {
		return MOBILE_NUMBER;
	}
	public void setMOBILE_NUMBER(String mOBILE_NUMBER) {
		MOBILE_NUMBER = mOBILE_NUMBER;
	}
	public String getErrorNo() {
		return errorNo;
	}
	public void setErrorNo(String errorNo) {
		this.errorNo = errorNo;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	public String getSUBSCRIBER_TYPE() {
		return SUBSCRIBER_TYPE;
	}
	public void setSUBSCRIBER_TYPE(String sUBSCRIBER_TYPE) {
		SUBSCRIBER_TYPE = sUBSCRIBER_TYPE;
	}
	public String getSEC_ADDRESS() {
		return SEC_ADDRESS;
	}
	public void setSEC_ADDRESS(String sEC_ADDRESS) {
		SEC_ADDRESS = sEC_ADDRESS;
	}
	public String getSEC_PHONE_NUM() {
		return SEC_PHONE_NUM;
	}
	public void setSEC_PHONE_NUM(String sEC_PHONE_NUM) {
		SEC_PHONE_NUM = sEC_PHONE_NUM;
	}
	public String getSUB_AREA() {
		return SUB_AREA;
	}
	public void setSUB_AREA(String sUB_AREA) {
		SUB_AREA = sUB_AREA;
	}
	public String getACCOUNTNO() {
		return ACCOUNTNO;
	}
	public void setACCOUNTNO(String aCCOUNTNO) {
		ACCOUNTNO = aCCOUNTNO;
	}
	public String getSTREET_ADDR() {
		return STREET_ADDR;
	}
	public void setSTREET_ADDR(String sTREET_ADDR) {
		STREET_ADDR = sTREET_ADDR;
	}
	public String getPREVIOUSDUE() {
		return PREVIOUSDUE;
	}
	public void setPREVIOUSDUE(String pREVIOUSDUE) {
		PREVIOUSDUE = pREVIOUSDUE;
	}
	public String getBILL_NO() {
		return BILL_NO;
	}
	public void setBILL_NO(String bILL_NO) {
		BILL_NO = bILL_NO;
	}
	public String getCITY() {
		return CITY;
	}
	public void setCITY(String cITY) {
		CITY = cITY;
	}
	public String getCOUNTRY() {
		return COUNTRY;
	}
	public void setCOUNTRY(String cOUNTRY) {
		COUNTRY = cOUNTRY;
	}
	public String getPLAN_ID() {
		return PLAN_ID;
	}
	public void setPLAN_ID(String pLAN_ID) {
		PLAN_ID = pLAN_ID;
	}
	public String getCURRENT_INVOICE() {
		return CURRENT_INVOICE;
	}
	public void setCURRENT_INVOICE(String cURRENT_INVOICE) {
		CURRENT_INVOICE = cURRENT_INVOICE;
	}
	public String getDUE_T() {
		return DUE_T;
	}
	public void setDUE_T(String dUE_T) {
		DUE_T = dUE_T;
	}
	public String getACCOUNT_PERIOD() {
		return ACCOUNT_PERIOD;
	}
	public void setACCOUNT_PERIOD(String aCCOUNT_PERIOD) {
		ACCOUNT_PERIOD = aCCOUNT_PERIOD;
	}
	
	
	public String getBILL_DATE() {
		return BILL_DATE;
	}

	public void setBILL_DATE(String bILL_DATE) {
		BILL_DATE = bILL_DATE;
	}

	public String getFULLNAME() {
		return FULLNAME;
	}
	public void setFULLNAME(String fULLNAME) {
		FULLNAME = fULLNAME;
	}
	public String getCELLULAR_PHONE_NUM() {
		return CELLULAR_PHONE_NUM;
	}
	public void setCELLULAR_PHONE_NUM(String cELLULAR_PHONE_NUM) {
		CELLULAR_PHONE_NUM = cELLULAR_PHONE_NUM;
	}
	public String getSTATE() {
		return STATE;
	}
	public void setSTATE(String sTATE) {
		STATE = sTATE;
	}
	public String getPackage_STATUS() {
		return Package_STATUS;
	}
	public void setPackage_STATUS(String package_STATUS) {
		Package_STATUS = package_STATUS;
	}
	public String getTOTAL_DUE() {
		return TOTAL_DUE;
	}
	public void setTOTAL_DUE(String tOTAL_DUE) {
		TOTAL_DUE = tOTAL_DUE;
	}
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	public String getPOSTAL_CODE() {
		return POSTAL_CODE;
	}
	public void setPOSTAL_CODE(String pOSTAL_CODE) {
		POSTAL_CODE = pOSTAL_CODE;
	}
	public String getMETRO_AREA() {
		return METRO_AREA;
	}
	public void setMETRO_AREA(String mETRO_AREA) {
		METRO_AREA = mETRO_AREA;
	}
	public String getBRANCH() {
		return BRANCH;
	}
	public void setBRANCH(String bRANCH) {
		BRANCH = bRANCH;
	}

	@Override
	public String toString() {
		return "GetSubscriberInfo [EMAIL_ADDR=" + EMAIL_ADDR + ", USER_ID=" + USER_ID + ", MOBILE_NUMBER=" + MOBILE_NUMBER + ", errorNo=" + errorNo + ", errorMessage=" + errorMessage + ", SUBSCRIBER_TYPE=" + SUBSCRIBER_TYPE + ", SEC_ADDRESS="
				+ SEC_ADDRESS + ", SEC_PHONE_NUM=" + SEC_PHONE_NUM + ", SUB_AREA=" + SUB_AREA + ", ACCOUNTNO=" + ACCOUNTNO + ", STREET_ADDR=" + STREET_ADDR + ", PREVIOUSDUE=" + PREVIOUSDUE + ", BILL_NO=" + BILL_NO + ", CITY=" + CITY + ", COUNTRY="
				+ COUNTRY + ", PLAN_ID=" + PLAN_ID + ", CURRENT_INVOICE=" + CURRENT_INVOICE + ", DUE_T=" + DUE_T + ", ACCOUNT_PERIOD=" + ACCOUNT_PERIOD + ", BILL_DATE=" + BILL_DATE + ", FULLNAME=" + FULLNAME + ", CELLULAR_PHONE_NUM="
				+ CELLULAR_PHONE_NUM + ", STATE=" + STATE + ", Package_STATUS=" + Package_STATUS + ", TOTAL_DUE=" + TOTAL_DUE + ", transactionId=" + transactionId + ", POSTAL_CODE=" + POSTAL_CODE + ", METRO_AREA=" + METRO_AREA + ", BRANCH=" + BRANCH
				+ ", UserNameToken=" + UserNameToken + "]";
	}
	
	
	
}
