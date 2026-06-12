import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class Logistics implements Runnable {
    private String name;
    private List<Transport> transports;  // 用来存储运输对象

    // 构造方法，初始化 name 和 transports
    public Logistics(String name) {
        this.name = name;
        this.transports = new ArrayList<>();
    }

    // 添加运输对象
    public void addTransport(PayedCustomedGood payedCustomedGood) {
        if (payedCustomedGood != null && payedCustomedGood.getTransport() != null) {
            transports.add(payedCustomedGood.getTransport());
        } else {
            System.out.println("Transport is null, cannot add to logistics.");
        }
    }

    /**
     * 模拟物流运输过程。
     * 该线程会定期检查运输状态并更新，同时通知客户取货。
     */
    @Override
    public void run() {
        try {
            executeTransportProcess();
        } catch (InterruptedException e) {
            handleInterruptedException(e);
        }
    }

    /**
     * 执行完整的运输流程。
     *
     * @throws InterruptedException 当线程在睡眠时被中断
     */
    private void executeTransportProcess() throws InterruptedException {
        System.out.println("物流公司" + name + "正在努力运输货物中...");

        // 暂停1秒钟，模拟运输操作的间隔时间
        TimeUnit.SECONDS.sleep(1);

        // 执行运输操作
        processTransports();
    }

    /**
     * 处理线程中断异常。
     *
     * @param exception 中断异常
     */
    private void handleInterruptedException(InterruptedException exception) {
        System.out.println("运输线程被中断: " + exception.getMessage());
        // 恢复中断状态，让调用方能够检测到
        Thread.currentThread().interrupt();
    }

    /**
     * 处理所有运输订单的状态更新和客户通知。
     */
    private void processTransports() {
        for (Transport transport : transports) {
            processSingleTransport(transport);
        }
    }

    /**
     * 处理单个运输订单。
     *
     * @param transport 要处理的运输订单
     */
    private void processSingleTransport(Transport transport) {
        if (transport == null) {
            return;
        }

        //System.out.println(transport);

        if (!"派送中".equals(transport.getState())) {
            return;
        }

        if (transport.updateState()) {
            notifyCustomerIfRegistered(transport);
        }
    }

    /**
     * 如果收货人是注册用户，则通知其取货。
     *
     * @param transport 运输订单信息
     */
    private void notifyCustomerIfRegistered(Transport transport) {
        String receiver = transport.getReceiver();
        if (receiver == null) {
            return;
        }

        if (OnlineShoppingStore.onlineShoppingStore.userList.containsKey(receiver)) {
            notifyCustomer(receiver, transport.getLogisticsId());
        }
    }

    // 将运输数据导出到文件
    public List<String> transportsToFile() {
        List<String> temp = new ArrayList<>();
        if (transports != null && !transports.isEmpty()) {
            for (Transport transport : transports) {
                if (transport != null) {
                    String transportInfo = name + "," + transport.toFile();
                    temp.add(transportInfo);
                }
            }
        }
        return temp;
    }

    // 通知客户取货
    public void notifyCustomer(String account, String logisticsId) {
        if (account == null || logisticsId == null) {
            return;  // 防止传入 null 值
        }

        if (OnlineShoppingStore.onlineShoppingStore.userList.containsKey(account)) {
            User user = OnlineShoppingStore.onlineShoppingStore.userList.get(account);

            if (user != null && user.payedgoodList != null) {
                for (int i = 0; i < user.payedgoodList.size(); ++i) {
                    PayedCustomedGood payedGood = user.payedgoodList.get(i);
                    if (payedGood != null && payedGood.getTransport() != null
                            && payedGood.getTransport().getLogisticsId().equals(logisticsId)) {
                        payedGood.getCustomeGood().setState("已送达");
                        OnlineShoppingStore.getInstance().userList.put(user.getAccount(),user);// 更新状态为已到货
                    }
                }
            }
        } else {
            System.out.println("User not found: " + account);
        }
    }

    public List<Transport> getTransports() {
        return transports;
    }

    public String getName() {
        return name;
    }
}

