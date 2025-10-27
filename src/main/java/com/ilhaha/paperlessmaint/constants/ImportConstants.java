package com.ilhaha.paperlessmaint.constants;

import java.util.Map;
import java.util.TreeMap;

/**
 * Excel 导入账号相关常量
 */
public final class ImportConstants {

    private ImportConstants() {
    }

    /**
     *  账号和维保单位信息表头映射表
     */
    public static final Map<Integer,String> ACCOUNT_TABLE_HEAD = new TreeMap<Integer,String>() {{
        put(0,"登录用户名");
        put(1,"电话号码");
        put(2,"单位统一社会信用代码");
        put(3,"维保单位名称");
        put(4,"所在区编码");
        put(5,"详细地址");
    }};


    /**
     *  电梯信息必填表头映射表
     */
    public static final Map<Integer,String> ELEVATOR_TABLE_REQUIRED_HEAD = new TreeMap<Integer,String>() {{
        put(0,"电梯名称");
        put(1,"设备代码");
        put(2,"设备品种");
        put(3,"使用单位");
        put(4,"电梯所在区编码");
        put(5,"电梯安装地址");
    }};

    /**
     *  电梯信息必填表头映射表
     */
    public static final Map<Integer,String> ELEVATOR_TABLE_NOT_REQUIRED_HEAD = new TreeMap<Integer,String>() {{
        put(6,"设备型号");
        put(7,"出厂编号");
        put(8,"制造单位名称");
        put(9,"施工单位名称");
        put(10,"安装单位名称");
        put(11,"安装日期");
        put(12,"检验日期");
        put(13,"下次检验日期");
        put(14,"限速器检验日期");
        put(15,"下次限速器检验日期");
        put(16,"使用场所");
        put(17,"使用登记编号");
        put(18,"使用单位内部编号");
    }};

    /**
     *  电梯类型映射表
     */
    public static final Map<String,String> ELEVATOR_TYPE = new TreeMap<String,String>() {{
        put("电梯 - ├─ 曳引驱动乘客电梯","3110");
        put("电梯 - ├─ 曳引驱动载货电梯","3120");
        put("电梯 - ├─ 强制驱动载货电梯","3130");
        put("电梯 ─ 液压驱动电梯","3200");
        put("电梯 - ├─ 液压乘客电梯","3210");
        put("电梯 ─ 曳引与强制驱动电梯","3100");
        put("电梯 - ├─ 液压载货电梯","3220");
        put("电梯 ─ 自动扶梯与自动人行道","3300");
        put("电梯 - ├─ 自动扶梯","3310");
        put("电梯 - ├─ 自动人行道","3320");
        put("电梯 ─ 其它类型电梯","3400");
        put("电梯 - ├─ 防爆电梯","3410");
        put("电梯 - ├─ 消防员电梯","3420");
        put("电梯 - ├─ 杂物电梯","3430");
    }};


    /**
     *  电梯使用映射表
     */
    public static final Map<String,Integer> ELEVATOR_USE_PLACE = new TreeMap<String,Integer>() {{
        put("住宒",5);
        put("政府机关",55);
        put("办公楼宇",10);
        put("商场超市",15);
        put("宾馆饭店",20);
        put("医院",25);
        put("学校",30);
        put("工厂",60);
        put("交通场所",35);
        put("文体娱场所",40);
        put("地铁站",45);
        put("其它场所",50);
    }};

    /**
     * 市级账号ID映射表
     */
    public static final Map<String, Long> CITY_USER_ID_MAP = new TreeMap<String, Long>() {{
        put("西安市", 49311L);
        put("铜川市", 59312L);
        put("宝鸡市", 49314L);
        put("咸阳市", 59311L);
        put("渭南市", 59313L);
        put("韩城市", 59337L);
        put("延安市", 59314L);
        put("汉中市", 59316L);
        put("榆林市", 59315L);
        put("安康市", 59317L);
        put("商洛市", 59318L);
        put("西咸新区", 59336L);
    }};

    /**
     * 监督管理局ID映射表
     */
    public static final Map<String, Long> CITY_REGULATOR_ORG_ID_MAP = new TreeMap<String, Long>() {{
        put("西安市", 19491L);
        put("铜川市", 29487L);
        put("宝鸡市", 19497L);
        put("咸阳市", 29486L);
        put("渭南市", 29488L);
        put("韩城市", 29518L);
        put("延安市", 29489L);
        put("汉中市", 29491L);
        put("榆林市", 29490L);
        put("安康市", 29492L);
        put("商洛市", 29493L);
        put("西咸新区", 29519L);
    }};

    /**
     * 检测单位ID映射表
     */
    public static final Map<String, Long> CITY_TEST_ORG_ID_MAP = new TreeMap<String, Long>() {{
        put("西安市", 19492L);
        put("铜川市", 29548L);
        put("宝鸡市", 19496L);
        put("咸阳市", 29549L);
        put("渭南市", 29550L);
        put("韩城市", 29551L);
        put("延安市", 29552L);
        put("汉中市", 29553L);
        put("榆林市", 29554L);
        put("安康市", 29555L);
        put("商洛市", 29556L);
        put("西咸新区", 29557L);
    }};

    /**
     * 账号和维保单位信息从第5行开始读（下标4）
     */
    public static final int ACCOUNT_ROW_NUM = 5;

    /**
     * 账号和维保单位信息账号读取的总列数
     */
    public static final int ACCOUNT_CELL_NUM = 6;

    /**
     * 电梯信息从第15行开始读（下标14）
     */
    public static final int ELEVATOR_ROW_NUM = 15;


}
