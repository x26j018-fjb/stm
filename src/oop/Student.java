package oop;

public class Student {
	private String stdNumber;	//学籍番号
	private String name;		//氏名
	private int age;			//年齢
	private double height;		//身長
	private double weight;		//体重
	
	// コンストラクタ（クラス名と同じ名前で作成）
	public Student(String stdNumber, String name, int age) {
		// 3つのフィールドを保存する
		this.setStdNumber(stdNumber);
		this.setName(name);
		this.setAge(age);
		System.out.println("学生インスタンスを生成しました。");
	}
	
	// コンストラクタのオーバーロード（身長と体重追加）
	public Student(String stdNumber, String name, int age, double height, double weight) {
		// 3つのフィールドを保存する
		this.setStdNumber(stdNumber);
		this.setName(name);
		this.setAge(age);
		// 2つフィールドも追加で保存する
		this.setHeight(height);
		this.setWeight(weight);
		System.out.println("学生インスタンス（身長と体重追加）を生成しました。");
	}


	//stdNumberのゲッタ
	public String getStdNumber() {
		return this.stdNumber;
	}

	//stdNumberのセッタ
	public void setStdNumber(String stdNumber) {
		this.stdNumber = stdNumber;
	}

	//nameのゲッタ
	public String getName() {
		return this.name;
	}

	//nameのセッタ
	public void setName(String name) {
		this.name = name;
	}

	//ageのゲッタ
	public int getAge() {
		return this.age;
	}

	//ageのセッタ
	public void setAge(int age) {
		if(age < 0.0) {
			System.out.println("年齢にマイナスの値は設定できません");
			return;
		}
		this.age=age;
	}

	//heightフィールドのゲッタ
	public double getHeight() {
		return this.height;
	}

	//heightフィールドのセッタ
	public void setHeight(double height) {
		if(height < 0.0 ) {
			System.out.println("身長にマイナスの値は設定できません");
			return;//エラーだったら終了
		}
		this.height = height;//チェックが必要なければこの行のみ
	}

	//weightフィールドのゲッタ
	public double getWeight() {
		return this.weight;
	}

	//weightフィールドのセッタ
	public void setWeight(double weight) {
		if(weight < 0.0 ) {
			System.out.println("身長にマイナスの値は設定できません");
			return;//エラーだったら終了
		}
		this.weight = weight;//チェックが必要なければこの行のみ
	}

	//学生情報表示
	public void printInfo() {
		System.out.println("学籍番号："+this.stdNumber);
		System.out.println("氏名："+this.name);
		System.out.println("年齢："+this.age);
		System.out.println("身長："+this.height);
		System.out.println("体重："+this.weight);	
	}

	//BMI値を計算して呼び出し元へ戻す、BMI取得メソッド
	public double getBmi() {
		double bmi = 
				this.weight /((this.height/100)*(this.height/100));
		return bmi;//呼び出し元へ返す
	}
	
	//getBmiのオーバーロード、体重を渡す
	public double getBmi(double weight) {
		double height = this.height / 100;
		double bmi = weight / (height*height);
		return bmi;
	}
	
	
	
	

	//年齢加算メソッド
	public void yearsLayter(int y) {
		//現在の年齢に指定年数(y)を加算して表示
		System.out.println(this.name+"さんは"+y+"年後"+(this.age+y)+"歳です");
	}

	//BMI値メッセージ表示メソッド
	public String getBmiMsg() {
		double bmi = this.getBmi();
		String result="";
		if(bmi < 18.5) {
			result="低体重";
		}else if(bmi < 25.0) {
			result = "普通体重";
		}else if(bmi < 30) {
			result ="肥満(1)";
		}else if(bmi < 35.0) {
			result ="肥満(2)";
		}else if(bmi < 40.0) {
			result ="肥満(3)";
		}else {
			result ="肥満(4)";
		}
		return result;
	}
	
	//BMI値メッセージ表示メソッドのオーバーロード
	public String getBmiMsg(double weight) {
		double bmi = this.getBmi(weight);
		String result="";
		if(bmi < 18.5) {
			result="低体重";
		}else if(bmi < 25.0) {
			result = "普通体重";
		}else if(bmi < 30) {
			result ="肥満(1)";
		}else if(bmi < 35.0) {
			result ="肥満(2)";
		}else if(bmi < 40.0) {
			result ="肥満(3)";
		}else {
			result ="肥満(4)";
		}
		return result;
	}






}
