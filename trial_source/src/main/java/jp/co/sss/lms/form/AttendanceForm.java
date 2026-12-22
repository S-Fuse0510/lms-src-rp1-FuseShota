package jp.co.sss.lms.form;

import java.util.LinkedHashMap;
import java.util.List;

import lombok.Data;

/**
 * 勤怠フォーム
 * 
 * @author 東京ITスクール
 */
@Data
public class AttendanceForm {

	/** LMSユーザーID */
	private Integer lmsUserId;
	/** グループID */
	private Integer groupId;
	/** 年間計画No */
	private String nenkanKeikakuNo;
	/** ユーザー名 */
	private String userName;
	/** 退校フラグ */
	private Integer leaveFlg;
	/** 退校日 */
	private String leaveDate;
	/** 退校日（表示用） */
	private String dispLeaveDate;
	/** 中抜け時間(プルダウン) */
	private LinkedHashMap<Integer, String> blankTimes;
	/** 日次の勤怠フォームリスト */
	private List<DailyAttendanceForm> attendanceList;
	//Fuse Shota 2026/12/15 task26対応 start
	/** 入力時間(プルダウン) */
	private LinkedHashMap<Integer, String> hourTimes;
	/** 入力分(プルダウン) */
	private LinkedHashMap<Integer, String> minuteTimes;
	//Fuse Shota 2026/12/15 task26対応 end
	//Fuse Shota 2026/12/18 task27対応 start
	/** エラーメッセージ */
	private List<String> errorMassages;
	//Fuse Shota 2026/12/18 task27対応 end

}
