/*     */ package gob.regionancash.rh.dto;
/*     */ import java.io.Serializable;
/*     */ import java.util.Collection;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import org.isobit.directory.jpa.Dependency;
/*     */ 
/*     */ public class AssistSummary implements Serializable {
/*     */   private String td;
/*     */   
/*     */   public int getPp() {
/*  12 */     return this.pp;
/*     */   }
/*     */   private int particularMinutes;
/*     */   private int pp;
/*     */   private int particularTime;
/*     */   
/*     */   public int getParticularMinutes() {
/*  19 */     return this.particularMinutes;
/*     */   }
/*     */   
/*     */   public void setParticularMinutes(int particularMinutes) {
/*  23 */     this.particularMinutes = particularMinutes;
/*     */   }
/*     */   
/*     */   public String getTd() {
/*  27 */     return this.td;
/*     */   }
/*     */   
/*     */   public void setTd(String td) {
/*  31 */     this.td = td;
/*     */   }
/*     */   
/*     */   public void setPp(int pp) {
/*  35 */     this.pp = pp;
/*     */   }
/*     */   
/*     */   public int getParticularTime() {
/*  39 */     return this.particularTime;
/*     */   }
/*     */   
/*     */   public void setParticularTime(int particularTime) {
/*  43 */     this.particularTime = particularTime;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  48 */   private HashMap children = new HashMap<>();
/*     */   
/*     */   private String code;
/*     */   
/*     */   private Long[][] times;
/*     */   private String[] status;
/*     */   private String boss;
/*     */   private int peopleId;
/*     */   private String fullName;
/*     */   private String position;
/*     */   private int tr;
/*     */   private int tp;
/*     */   private int v;
/*     */   private int l;
/*     */   private int lgh;
/*     */   private int dm;
/*     */   private int dmc;
/*     */   private int f;
/*     */   private int workedDays;
/*     */   private int hours;
/*     */   private String delay;
/*     */   private String tolerance;
/*     */   private Long accumulatedSeconds;
/*     */   private Long seconds;
/*     */   private List data;
/*     */   private Integer dependencyId;
/*     */   private Dependency dependency;
/*     */   private String laborRegime;
/*     */   
/*     */   public String getLaborRegime() {
/*  78 */     return this.laborRegime;
/*     */   }
/*     */   
/*     */   public void setLaborRegime(String laborRegime) {
/*  82 */     this.laborRegime = laborRegime;
/*     */   }
/*     */   
/*     */   public AssistSummary get(Object k) {
/*  86 */     return (AssistSummary)this.children.get(k);
/*     */   }
/*     */   
/*     */   public Collection values() {
/*  90 */     return this.children.values();
/*     */   }
/*     */   
/*     */   public void put(Object k, Object o) {
/*  94 */     this.children.put(k, o);
/*     */   }
/*     */   
/*     */   public Long[][] getTimes() {
/*  98 */     return this.times;
/*     */   }
/*     */   
/*     */   public void setTimes(Long[][] times) {
/* 102 */     this.times = times;
/*     */   }
/*     */   
/*     */   public String getTolerance() {
/* 106 */     return this.tolerance;
/*     */   }
/*     */   
/*     */   public void setTolerance(String tolerance) {
/* 110 */     this.tolerance = tolerance;
/*     */   }
/*     */   
/*     */   public List getData() {
/* 114 */     return this.data;
/*     */   }
/*     */   
/*     */   public void setData(List data) {
/* 118 */     this.data = data;
/*     */   }
/*     */   
/*     */   public String getDelay() {
/* 122 */     return this.delay;
/*     */   }
/*     */   
/*     */   public void setDelay(String minutes) {
/* 126 */     this.delay = minutes;
/*     */   }
/*     */   
/*     */   public Long getAccumulatedSeconds() {
/* 130 */     return this.accumulatedSeconds;
/*     */   }
/*     */   
/*     */   public void setAccumulatedSeconds(Long accumulatedSeconds) {
/* 134 */     this.accumulatedSeconds = accumulatedSeconds;
/*     */   }
/*     */   
/*     */   public Long getSeconds() {
/* 138 */     return this.seconds;
/*     */   }
/*     */   
/*     */   public void setSeconds(Long seconds) {
/* 142 */     this.seconds = seconds;
/*     */   }
/*     */   
/*     */   public String getCode() {
/* 146 */     return this.code;
/*     */   }
/*     */   
/*     */   public void setCode(String code) {
/* 150 */     this.code = code;
/*     */   }
/*     */   
/*     */   public Integer getDependencyId() {
/* 154 */     return this.dependencyId;
/*     */   }
/*     */   
/*     */   public void setDependencyId(Integer dependencyId) {
/* 158 */     this.dependencyId = dependencyId;
/*     */   }
/*     */   
/*     */   public Dependency getDependency() {
/* 162 */     return this.dependency;
/*     */   }
/*     */   
/*     */   public void setDependency(Dependency dependency) {
/* 166 */     this.dependency = dependency;
/*     */   }
/*     */   
/*     */   public String[] getStatus() {
/* 170 */     return this.status;
/*     */   }
/*     */   
/*     */   public int getPeopleId() {
/* 174 */     return this.peopleId;
/*     */   }
/*     */   
/*     */   public void setPeopleId(int peopleId) {
/* 178 */     this.peopleId = peopleId;
/*     */   }
/*     */   
/*     */   public void setStatus(String[] status) {
/* 182 */     this.status = status;
/*     */   }
/*     */   
/*     */   public String getBoss() {
/* 186 */     return this.boss;
/*     */   }
/*     */   
/*     */   public void setBoss(String boss) {
/* 190 */     this.boss = boss;
/*     */   }
/*     */   
/*     */   public String getFullName() {
/* 194 */     return this.fullName;
/*     */   }
/*     */   
/*     */   public void setFullName(String fullName) {
/* 198 */     this.fullName = fullName;
/*     */   }
/*     */   
/*     */   public String getPosition() {
/* 202 */     return this.position;
/*     */   }
/*     */   
/*     */   public void setPosition(String position) {
/* 206 */     this.position = position;
/*     */   }
/*     */   
/*     */   public int getTr() {
/* 210 */     return this.tr;
/*     */   }
/*     */   
/*     */   public void setTr(int tr) {
/* 214 */     this.tr = tr;
/*     */   }
/*     */   
/*     */   public int getTp() {
/* 218 */     return this.tp;
/*     */   }
/*     */   
/*     */   public void setTp(int tp) {
/* 222 */     this.tp = tp;
/*     */   }
/*     */   
/*     */   public int getV() {
/* 226 */     return this.v;
/*     */   }
/*     */   
/*     */   public void setV(int v) {
/* 230 */     this.v = v;
/*     */   }
/*     */   
/*     */   public int getL() {
/* 234 */     return this.l;
/*     */   }
/*     */   
/*     */   public void setL(int l) {
/* 238 */     this.l = l;
/*     */   }
/*     */   
/*     */   public int getLgh() {
/* 242 */     return this.lgh;
/*     */   }
/*     */   
/*     */   public void setLgh(int lgh) {
/* 246 */     this.lgh = lgh;
/*     */   }
/*     */   
/*     */   public int getDm() {
/* 250 */     return this.dm;
/*     */   }
/*     */   
/*     */   public void setDm(int dm) {
/* 254 */     this.dm = dm;
/*     */   }
/*     */   
/*     */   public int getDmc() {
/* 258 */     return this.dmc;
/*     */   }
/*     */   
/*     */   public void setDmc(int dmc) {
/* 262 */     this.dmc = dmc;
/*     */   }
/*     */   
/*     */   public int getF() {
/* 266 */     return this.f;
/*     */   }
/*     */   
/*     */   public void setF(int f) {
/* 270 */     this.f = f;
/*     */   }
/*     */   
/*     */   public int getWorkedDays() {
/* 274 */     return this.workedDays;
/*     */   }
/*     */   
/*     */   public void setWorkedDays(int workedDays) {
/* 278 */     this.workedDays = workedDays;
/*     */   }
/*     */   
/*     */   public int getHours() {
/* 282 */     return this.hours;
/*     */   }
/*     */   
/*     */   public void setHours(int hours) {
/* 286 */     this.hours = hours;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 291 */     return "AssistSummary{code=" + this.code + ", peopleId=" + this.peopleId + ", fullName=" + this.fullName + '}';
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/dto/AssistSummary.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */