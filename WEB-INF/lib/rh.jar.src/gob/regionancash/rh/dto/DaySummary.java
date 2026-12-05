/*     */ package gob.regionancash.rh.dto;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ 
/*     */ public class DaySummary
/*     */   implements Serializable {
/*     */   private String dayName;
/*     */   private List exceptions;
/*     */   private String entry;
/*     */   private String breaking;
/*     */   private String out;
/*     */   private long entryDelaySeconds;
/*     */   private long breakDelaySeconds;
/*     */   private int day;
/*     */   private Date date;
/*     */   
/*     */   public String getOut() {
/*  20 */     return this.out;
/*     */   }
/*     */   
/*     */   public void setOut(String out) {
/*  24 */     this.out = out;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  35 */   private String decision = "";
/*     */   
/*  37 */   private String remark = ""; private String fullName;
/*     */   
/*     */   public int getDay() {
/*  40 */     return this.day;
/*     */   }
/*     */   private int period;
/*     */   public void setDay(int dayMonth) {
/*  44 */     this.day = dayMonth;
/*     */   }
/*     */   
/*     */   public String getDayName() {
/*  48 */     return this.dayName;
/*     */   }
/*     */   
/*     */   public void setDayName(String dayName) {
/*  52 */     this.dayName = dayName;
/*     */   }
/*     */   
/*     */   public String getEntry() {
/*  56 */     return this.entry;
/*     */   }
/*     */   
/*     */   public void setEntry(String entry) {
/*  60 */     this.entry = entry;
/*     */   }
/*     */   
/*     */   public String getBreaking() {
/*  64 */     return this.breaking;
/*     */   }
/*     */   
/*     */   public void setBreaking(String breaking) {
/*  68 */     this.breaking = breaking;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getFullName() {
/*  76 */     return this.fullName;
/*     */   }
/*     */   
/*     */   public void setFullName(String fullName) {
/*  80 */     this.fullName = fullName;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  85 */   private String foul = "";
/*     */   
/*  87 */   private String particular = "";
/*     */   
/*  89 */   private String tolerance = "";
/*     */   
/*     */   public Date getDate() {
/*  92 */     return this.date;
/*     */   }
/*     */   
/*     */   public String getDecision() {
/*  96 */     return this.decision;
/*     */   }
/*     */   
/*     */   public void setDecision(String decision) {
/* 100 */     this.decision = decision;
/*     */   }
/*     */   
/*     */   public String getRemark() {
/* 104 */     return this.remark;
/*     */   }
/*     */   
/*     */   public void setRemark(String remark) {
/* 108 */     this.remark = remark;
/*     */   }
/*     */   
/*     */   public void setDate(Date date) {
/* 112 */     this.date = date;
/*     */   }
/*     */   
/*     */   public int getPeriod() {
/* 116 */     return this.period;
/*     */   }
/*     */   
/*     */   public void setPeriod(int period) {
/* 120 */     this.period = period;
/*     */   }
/*     */   
/*     */   public String getFoul() {
/* 124 */     return this.foul;
/*     */   }
/*     */   
/*     */   public void setFoul(String foul) {
/* 128 */     this.foul = foul;
/*     */   }
/*     */   
/*     */   public String getParticular() {
/* 132 */     return this.particular;
/*     */   }
/*     */   
/*     */   public void setParticular(String particular) {
/* 136 */     this.particular = particular;
/*     */   }
/*     */   
/*     */   public String getTolerance() {
/* 140 */     return this.tolerance;
/*     */   }
/*     */   
/*     */   public void setTolerance(String tolerance) {
/* 144 */     this.tolerance = tolerance;
/*     */   }
/*     */   
/*     */   public List getExceptions() {
/* 148 */     return this.exceptions;
/*     */   }
/*     */   
/*     */   public void setExceptions(List exceptions) {
/* 152 */     this.exceptions = exceptions;
/*     */   }
/*     */   
/*     */   public long getEntryDelaySeconds() {
/* 156 */     return this.entryDelaySeconds;
/*     */   }
/*     */   
/*     */   public void setEntryDelaySeconds(long entryDelaySeconds) {
/* 160 */     this.entryDelaySeconds = entryDelaySeconds;
/*     */   }
/*     */   
/*     */   public long getBreakDelaySeconds() {
/* 164 */     return this.breakDelaySeconds;
/*     */   }
/*     */   
/*     */   public void setBreakDelaySeconds(long breakDelaySeconds) {
/* 168 */     this.breakDelaySeconds = breakDelaySeconds;
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/dto/DaySummary.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */