import java.util.Scanner;

public class Wuziqi {

    // 五子棋棋盘
    private String[][] qipan;
    // 横数
    private int heng;
    // 列数
    private int lie;

    // 构造方法
    public Wuziqi(int heng, int lie){
        this.heng = heng;
        this.lie = lie;
        this.qipan = new String[this.heng][this.lie];

    }

    // 遍历
    public void bianli() {
        // 坐标系列号表头
        StringBuilder header = new StringBuilder();
        for (int j = 0; j < lie; j++) {
            header.append(coordLabel(j)).append(" ");
        }
        System.out.println(header);

        // 棋盘遍历
        for (int i = 0; i < qipan.length; i++) {
            for (int j = 0; j < qipan[i].length; j++) {
                System.out.print(qipan[i][j] + " ");
            }

            System.out.println(coordLabel(i));//坐标系横向表头
        }
    }

    // 通用的坐标标签函数
    private String coordLabel(int num) {
        if (num < 10) return String.valueOf(num);
        if (num < 36) return String.valueOf((char) ('a' + num - 10));
        return String.valueOf(num); // 超 36 列兜底，避免越界
    }

    // 赋值
    public void fuzhi() {
        for (int i = 0; i < qipan.length; i++) {
            for (int j = 0; j < qipan[i].length; j++) {
                qipan[i][j] = ".";
            }
        }
    }

    // 测试摆子
    public void baizi() {
        // qipan[5][8] = "w";
        qipan[6][9] = "v";
        qipan[7][10] = "v";
        qipan[8][11] = "v";
        qipan[9][12] = "v";
        qipan[11][14] = "c";

    }

    // 落子判断五子连珠方法
    public boolean lianzhu(String qizi, int x, int y) {
        // 落子不能为null或者是.
        if (qizi == null || ".".equals(qizi)) {
            // System.out.println("棋子颜色无效");
            return false;
        }
        
        // 坐标范围校验
        if (x < 0 || y < 0 || x > heng - 1 || y > lie - 1) {
            // System.out.println("坐标超出棋盘，无效落子！");
            return false;
        }

        // 起点得是这个颜色的棋子
        if (!qizi.equals(qipan[x][y])) {
            // System.out.println("该位置已有棋子，无效落子");
            return false;
        }

        // 五子连珠计数器
        int wuzilianzhu = 1;

        // 向上查找五子连珠 假设x=5 y=8
        for (int i = x; i > 0; i--) {
            // System.out.println("棋子: " + qipan[i - 1][y]);
            if (qizi.equals(qipan[i - 1][y])) {
                wuzilianzhu++;
                // System.out.println("正在向上统计五子连珠: " + wuzilianzhu);
            } else {
                break;
            }
        }

        // 向下查找五子连珠
        for (int i = x; i < heng - 1; i++) {
            // System.out.println("棋子: " + qipan[i + 1][y]);
            if (qizi.equals(qipan[i + 1][y])) {
                wuzilianzhu++;
                // System.out.println("正在向下统计五子连珠: " + wuzilianzhu);
            } else {
                break;
            }

        }

        if (wuzilianzhu >= 5) {
            return true;
        }

        // System.out.println(wuzilianzhu);

        // 重设统计器
        wuzilianzhu = 1;

        // 向左查找五子连珠
        for (int i = y; i > 0; i--) {
            // System.out.println("棋子: " + qipan[x][i - 1]);
            if (qizi.equals(qipan[x][i - 1])) {
                wuzilianzhu++;
                // System.out.println("正在向左统计五子连珠: " + wuzilianzhu);
            } else {
                break;
            }

        }

        // 向右查找五子连珠
        for (int i = y; i < lie - 1; i++) {
            // System.out.println("棋子: " + qipan[x][i + 1]);
            if (qizi.equals(qipan[x][i + 1])) {
                wuzilianzhu++;
                // System.out.println("正在向右统计五子连珠: " + wuzilianzhu);
            } else {
                break;
            }
        }

        if (wuzilianzhu >= 5) {
            return true;
        }

        // System.out.println(wuzilianzhu);

        // 重设统计器
        wuzilianzhu = 1;

        // 左上斜查找五子连珠
        // 假设落子x=5 y=8
        // 4   7
        // 3 6
        // 2 5
        // 1 4
        // 0 3
        for (int i = x,j = y; i > 0 && j > 0; i--,j--) {
            // System.out.println("棋子" + qipan[i - 1][j - 1]);
            // System.out.println("x = " + (i - 1) + "y = " + (j - 1));
            if (qizi.equals(qipan[i - 1][j - 1])) {
                wuzilianzhu++;
                // System.out.println("正在向左上斜统计五子连珠: " + wuzilianzhu);
            } else {
                break;
            }

        }

        // 右下斜查找五子连珠
        // 假设落子x=5 y=8
        // 6   9
        // 7 10
        // 8 11
        // 9 12
        // 11 14
        for (int i = x, j = y; i < heng - 1 && j < lie - 1; i++,j++) {
            // System.out.println("棋子" + qipan[i + 1][j + 1]);
            // System.out.println("x = " + (i + 1) + "y = " + (j + 1));
            if (qizi.equals(qipan[i + 1][j + 1])) {
                wuzilianzhu++;
                // System.out.println("正在向右下斜统计五子连珠: " + wuzilianzhu);
            } else {
                break;
            }
        }

        if (wuzilianzhu >= 5) {
            return true;
        }

        // System.out.println(wuzilianzhu);

        // 重设统计器
        wuzilianzhu = 1;

        // 右上斜查找五子连珠
        // 假设落子x=5 y=8
        // 4   9
        // 3 10
        // 2 11
        // 1 12
        // 0 13
        for (int i = x, j = y; i > 0 && j < lie - 1; i--,j++) {
            // System.out.println("棋子" + qipan[i - 1][j + 1]);
            // System.out.println("x = " + (i - 1) + "y = " + (j + 1));
            if (qizi.equals(qipan[i - 1][j + 1])) {
                wuzilianzhu++;
                // System.out.println("正在向右上斜统计五子连珠: " + wuzilianzhu);
            } else {
                break;
            }
        }

        // 左下斜查找五子连珠
        // 假设落子x=5 y=8
        // 6   7
        // 7 6
        // 8 5
        // 9 4
        // 13 0
        for (int i = x, j = y; i < heng - 1 && j > 0; i++, j--) {
            // System.out.println("棋子" + qipan[i + 1][j - 1]);
            // System.out.println("x = " + (i + 1) + "y = " + (j - 1));
            if (qizi.equals(qipan[i + 1][j - 1])) {
                wuzilianzhu++;
                // System.out.println("正在向左下斜统计五子连珠: " + wuzilianzhu);
            } else {
                break;
            }
        }

        if (wuzilianzhu >= 5) {
            return true;
        }

        // System.out.println(wuzilianzhu);

        return false;

    }
    
    // 落子
    public boolean luozi(String qizi, int x, int y) {
        // 落子不能为null或者是.
        if (qizi == null || ".".equals(qizi)) {
            System.out.println("棋子颜色无效");
            return false;
        }
        
        // 坐标范围校验
        if (x < 0 || y < 0 || x > heng - 1 || y > lie - 1) {
            System.out.println("坐标超出棋盘，无效落子！");
            return false;
        }

        // 落子位置有棋子不能再落了
        if (!".".equals(qipan[x][y])) {
            System.out.println("该位置已有棋子，无效落子");
            return false;
        }
        
        // 落子
        qipan[x][y] = qizi;
        return true;
    }

    public static void main(String[] args) {
        // Wuziqi wuziqi = new Wuziqi(15,15);
        // wuziqi.fuzhi();//初始化棋盘
        // wuziqi.bianli();
        // wuziqi.baizi();
        // wuziqi.bianli();
        // boolean wu = wuziqi.lianzhu("v",5,8);
        // System.out.println("是否存在五子连珠: " + wu);

        Wuziqi wuziqi = new Wuziqi(15,15);//初始化棋盘
        wuziqi.fuzhi();//初始化棋子
        wuziqi.bianli();//遍历
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.println("请输入落子颜色、x、y坐标 如: x 5 8");
            String qizi = sc.next();
            int x = sc.nextInt();
            int y = sc.nextInt();
            
            // 落子
            boolean luo = wuziqi.luozi(qizi,x,y);
            if (!luo) {
                continue;
            }
            
            //五子连珠判断方法
            boolean bool = wuziqi.lianzhu(qizi,x,y);
            wuziqi.bianli();//遍历
            if (bool) {
                System.out.println("恭喜！已完成五子连珠！！");
                break;
            } else {
                System.out.println("未形成五子连珠，继续努力...");
            }
        }

    }

    // 五子棋

}

