package dgilboa.rockthejvm.zio.part2effects

import zio.*
class ZIOErrorHandling extends ZIOAppDefault {

  // Exce 1 - make this effect fail with a TYPED error
  val aBadFailure = ZIO.succeed[Int](throw new RuntimeException("this is bad!"))
  val myGoodFailure: ZIO[Any, Cause[Nothing], Int] = aBadFailure.sandbox // makes the type to be with Cause
  val myGoodFailure_v2: ZIO[Any, Throwable, Int] = aBadFailure.unrefine {
    case e => e
  }

  // Exec 2 - transform a zio into another zio with a narrower exception type
  import java.io.IOException
  def IOException[R,A](zio: ZIO[R, Throwable, A]): ZIO[R, IOException, A] =
    zio.refineOrDie{
      case ioe: IOException => ioe
    }

    // exec 3
//    def left[R, E, A, B](zio: ZIO[R, E, Either[A, B]]): ZIO[R, Either[E, A], B] =
//      zio.foldZIO(
//        failure => ZIO.fail(Left(failure)),
//        success => success match {
//          case Left(a) => ZIO.fail(Right(a))
//          case Right(b) => ZIO.succeed(b)
//        }
//      )


}
