/*     */ package gob.regionancash.hd.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.Table;
/*     */ import javax.validation.constraints.NotNull;
/*     */ import javax.validation.constraints.Size;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "per_dedicacion")
/*     */ public class PerDedicacion
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "iddedicacion")
/*     */   private Integer id;
/*     */   @Size(max = 30)
/*     */   @Column(name = "nombre")
/*     */   private String name;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Size(min = 1, max = 6)
/*     */   @Column(name = "sigla")
/*     */   private String sigla;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "parcial")
/*     */   private int parcial;
/*     */   
/*     */   public PerDedicacion() {}
/*     */   
/*     */   public PerDedicacion(Integer iddedicacion) {
/*  45 */     this.id = iddedicacion;
/*     */   }
/*     */   
/*     */   public Integer getId() {
/*  49 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Integer id) {
/*  53 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getName() {
/*  57 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String name) {
/*  61 */     this.name = name;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSigla() {
/*  66 */     return this.sigla;
/*     */   }
/*     */   
/*     */   public void setSigla(String sigla) {
/*  70 */     this.sigla = sigla;
/*     */   }
/*     */   
/*     */   public int getParcial() {
/*  74 */     return this.parcial;
/*     */   }
/*     */   
/*     */   public void setParcial(int parcial) {
/*  78 */     this.parcial = parcial;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  83 */     int hash = 0;
/*  84 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/*  85 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  91 */     if (!(object instanceof PerDedicacion)) {
/*  92 */       return false;
/*     */     }
/*  94 */     PerDedicacion other = (PerDedicacion)object;
/*  95 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/*  96 */       return false;
/*     */     }
/*  98 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 103 */     return "gob.regionancash.hd.jpa.PerDedicacion[ iddedicacion=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/hd/jpa/PerDedicacion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */