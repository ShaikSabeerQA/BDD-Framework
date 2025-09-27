package com.Automation.Utils;

public enum DocumentText {

	MODOFICATION("Subject: Revision of QA SOP: Handling of Deviation Reports"),
	ADDITIONAL_TEXT("Title: Update to SOP on Deviation Handling\r\n" + "SOP Number: QA-SOP-003\r\n" + "Purpose:\r\n"
			+ "To revise the Standard Operating Procedure for handling deviations to improve clarity and ensure compliance with updated regulatory standards.\r\n"
			+ "\r\n" + "Scope:\r\n"
			+ "This updated SOP applies to all personnel in the Quality Assurance (QA) department involved in documenting, investigating, and approving deviation reports.\r\n"
			+ "\r\n" + "Reason for Change:\r\n"
			+ "Regulatory Update: Aligning with the latest FDA guidelines for deviation reporting.\r\n"
			+ "Process Enhancement: Enhancing clarity in root cause analysis steps.\r\n"
			+ "System Integration: Incorporating the use of the new electronic Quality Management System (eQMS).\r\n"
			+ "Description of Changes:\r\n"
			+ "Section 2.3: Modified the definition of “Critical Deviation” to include equipment malfunctions.\r\n"
			+ "Section 4.5: Updated the flowchart for deviation classification to reflect the new reporting timelines.\r\n"
			+ "Previous timeline: “Report within 5 working days”\r\n"
			+ "Revised timeline: “Report within 3 working days.”\r\n"
			+ "Section 5.2: Added detailed instructions for documenting corrective and preventive actions (CAPA) in the eQMS.\r\n"
			+ "Section 6.1: Included a new subsection for annual trend analysis of deviations.\r\n"
			+ "Impact Analysis:\r\n"
			+ "Quality Impact: Ensures a more robust and timely approach to managing deviations, thereby reducing the risk of recurring issues.\r\n"
			+ "Compliance Impact: Meets the requirements outlined in ICH Q10 and FDA 21 CFR Part 211.192.\r\n"
			+ "Operational Impact: Streamlines deviation handling and CAPA documentation using eQMS, saving time and resources.\r\n"
			+ "Training Requirements:\r\n"
			+ "All QA personnel must complete mandatory training on the revised SOP within 15 days of its issuance.\r\n"
			+ "Training sessions will include hands-on practice with the new eQMS deviation module.\r\n"
			+ "Training records will be maintained per QA-TPL-001.\r\n" + "Approval Process:\r\n"
			+ "Draft reviewed by: [Jane Doe, QA Manager]\r\n" + "Approved by: [John Smith, Head of QA]\r\n"
			+ "Effective Date:\r\n" + "[Insert date]\r\n" + "\r\n" + "Attachments:\r\n"
			+ "Revised SOP Document (QA-SOP-003-Rev1).\r\n" + "Updated deviation classification flowchart.\r\n"
			+ "Training plan for eQMS implementation.");

	private final String text;

	DocumentText(String text) {
		this.text = text;
	}

	public String getText() {
		return text;
	}

}
