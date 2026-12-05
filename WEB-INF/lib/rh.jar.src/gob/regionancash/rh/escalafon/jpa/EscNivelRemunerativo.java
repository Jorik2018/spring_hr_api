/*     */ package gob.regionancash.rh.escalafon.jpa;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.List;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
/*     */ import javax.persistence.OneToMany;
/*     */ import javax.persistence.Table;
/*     */ import javax.xml.bind.annotation.XmlRootElement;
/*     */ import javax.xml.bind.annotation.XmlTransient;
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "esc_nivel_remunerativo")
/*     */ @XmlRootElement
/*     */ public class EscNivelRemunerativo
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id_nivel")
/*     */   private Short idNivel;
/*     */   @Basic(optional = false)
/*     */   @Column(name = "nivel")
/*     */   private String nivel;
/*     */   @OneToMany(mappedBy = "nivelRem")
/*     */   private List<EscCap> escCapList;
/*     */   @JoinColumn(name = "id_go", referencedColumnName = "id_go")
/*     */   @ManyToOne(optional = false)
/*     */   private EscGrupoOcupacional idGo;
/*     */   
/*     */   public EscNivelRemunerativo() {}
/*     */   
/*     */   public EscNivelRemunerativo(Short idNivel) {
/*  39 */     this.idNivel = idNivel;
/*     */   }
/*     */   
/*     */   public EscNivelRemunerativo(Short idNivel, String nivel) {
/*  43 */     this.idNivel = idNivel;
/*  44 */     this.nivel = nivel;
/*     */   }
/*     */   
/*     */   public Short getIdNivel() {
/*  48 */     return this.idNivel;
/*     */   }
/*     */   
/*     */   public void setIdNivel(Short idNivel) {
/*  52 */     this.idNivel = idNivel;
/*     */   }
/*     */   
/*     */   public String getNivel() {
/*  56 */     return this.nivel;
/*     */   }
/*     */   
/*     */   public void setNivel(String nivel) {
/*  60 */     this.nivel = nivel;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<EscCap> getEscCapList() {
/*  65 */     return this.escCapList;
/*     */   }
/*     */   
/*     */   public void setEscCapList(List<EscCap> escCapList) {
/*  69 */     this.escCapList = escCapList;
/*     */   }
/*     */   
/*     */   public EscGrupoOcupacional getIdGo() {
/*  73 */     return this.idGo;
/*     */   }
/*     */   
/*     */   public void setIdGo(EscGrupoOcupacional idGo) {
/*  77 */     this.idGo = idGo;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  82 */     int hash = 0;
/*  83 */     hash += (this.idNivel != null) ? this.idNivel.hashCode() : 0;
/*  84 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  90 */     if (!(object instanceof EscNivelRemunerativo)) {
/*  91 */       return false;
/*     */     }
/*  93 */     EscNivelRemunerativo other = (EscNivelRemunerativo)object;
/*  94 */     if ((this.idNivel == null && other.idNivel != null) || (this.idNivel != null && !this.idNivel.equals(other.idNivel))) {
/*  95 */       return false;
/*     */     }
/*  97 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 102 */     return "org.jsuns.escalafon.jpa.EscNivelRemunerativo[ idNivel=" + this.idNivel + " ]";
/*     */   }
/*     */ }


/* Location:              /Users/ealarcop/Downloads/rh_web_admin.war!/WEB-INF/lib/rh.jar!/gob/regionancash/rh/escalafon/jpa/EscNivelRemunerativo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */