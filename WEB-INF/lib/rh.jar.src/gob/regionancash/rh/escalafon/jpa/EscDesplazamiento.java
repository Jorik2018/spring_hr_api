/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.List;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.CascadeType;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.OneToMany;
/*     */ import javax.persistence.Table;
/*     */ import javax.xml.bind.annotation.XmlRootElement;
/*     */ import javax.xml.bind.annotation.XmlTransient;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_desplazamiento")
/*     */ @XmlRootElement
/*     */ public class EscDesplazamiento
/*     */   implements Serializable {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_desp")
/*     */   private Short idDesp;
/*     */   @Column(name = "desp_personal")
/*     */   private String despPersonal;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idDesp")
/*     */   private List<EscEncargatura> escEncargaturasList;
/*     */   @OneToMany(mappedBy = "escDesplazamiento")
/*     */   private List<EscCarreraLaboral> escCarreraLaboralList;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idDesp")
/*     */   private List<EscPersDep> escPersDepList;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idDesp")
/*     */   private List<EscRotacion> escRotacionesList;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idDesp")
/*     */   private List<EscRotacionCas> escRotacionesCasList;
/*     */   
/*     */   public EscDesplazamiento() {}
/*     */   
/*     */   public EscDesplazamiento(Short idDesp) {
/*  41 */     this.idDesp = idDesp;
/*     */   }
/*     */   
/*     */   public Short getIdDesp() {
/*  45 */     return this.idDesp;
/*     */   }
/*     */   
/*     */   public void setIdDesp(Short idDesp) {
/*  49 */     this.idDesp = idDesp;
/*     */   }
/*     */   
/*     */   public String getDespPersonal() {
/*  53 */     return this.despPersonal;
/*     */   }
/*     */   
/*     */   public void setDespPersonal(String despPersonal) {
/*  57 */     this.despPersonal = despPersonal;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscEncargatura> getEscEncargaturasList() {
/*  62 */     return this.escEncargaturasList;
/*     */   }
/*     */   
/*     */   public void setEscEncargaturasList(List<EscEncargatura> escEncargaturasList) {
/*  66 */     this.escEncargaturasList = escEncargaturasList;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscCarreraLaboral> getEscCarreraLaboralList() {
/*  71 */     return this.escCarreraLaboralList;
/*     */   }
/*     */   
/*     */   public void setEscCarreraLaboralList(List<EscCarreraLaboral> escCarreraLaboralList) {
/*  75 */     this.escCarreraLaboralList = escCarreraLaboralList;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscPersDep> getEscPersDepList() {
/*  80 */     return this.escPersDepList;
/*     */   }
/*     */   
/*     */   public void setEscPersDepList(List<EscPersDep> escPersDepList) {
/*  84 */     this.escPersDepList = escPersDepList;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscRotacion> getEscRotacionesList() {
/*  89 */     return this.escRotacionesList;
/*     */   }
/*     */   
/*     */   public void setEscRotacionesList(List<EscRotacion> escRotacionesList) {
/*  93 */     this.escRotacionesList = escRotacionesList;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscRotacionCas> getEscRotacionesCasList() {
/*  98 */     return this.escRotacionesCasList;
/*     */   }
/*     */   
/*     */   public void setEscRotacionesCasList(List<EscRotacionCas> escRotacionesCasList) {
/* 102 */     this.escRotacionesCasList = escRotacionesCasList;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 107 */     int hash = 0;
/* 108 */     hash += (this.idDesp != null) ? this.idDesp.hashCode() : 0;
/* 109 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 115 */     if (!(object instanceof EscDesplazamiento)) {
/* 116 */       return false;
/*     */     }
/* 118 */     EscDesplazamiento other = (EscDesplazamiento)object;
/* 119 */     if ((this.idDesp == null && other.idDesp != null) || (this.idDesp != null && !this.idDesp.equals(other.idDesp))) {
/* 120 */       return false;
/*     */     }
/* 122 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 127 */     return "org.jsuns.escalafon.jpa.EscDesplazamiento[ idDesp=" + this.idDesp + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscDesplazamiento.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */